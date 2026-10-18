package com.sauter001.hibernatepracticelab.lab2;

import com.sauter001.hibernatepracticelab.domain.entity.Reservation;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.dialect.Dialect;
import org.hibernate.engine.spi.SessionFactoryImplementor;
import org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

/**
 * hibernate-labs-v3 실습 2. DB를 바꾸면 SQL이 어디서부터 갈라지는가.
 * 쿼리는 여기 두고, 자식 클래스는 컨테이너만 갈아끼운다. 조건이 DB 하나만 달라진다는 게 코드로 보장된다.
 *
 * 쿼리마다 build/lab2/{db}/{쿼리}/ 아래에 1-sqm.txt, 2-sql-ast.txt, 3-sql.txt가 생긴다.
 * 두 DB를 다 돌린 뒤 같은 층끼리 비교한다 (절차 3번, 반드시 한다).
 *   git diff --no-index build/lab2/mysql build/lab2/postgresql
 *
 * 덤프 프린터는 트리 전부를 찍지 않는다. 파일이 같다는 건 "찍힌 범위가 같다"는 뜻까지만이다.
 * 각 덤프에 무엇이 찍혔고 무엇이 빠졌는지부터 확인하고 비교한다.
 */
abstract class BackendBranchTestBase {

    private static final Path OUT = Path.of("build", "lab2");

    @PersistenceContext
    EntityManager em;

    abstract String dbDir();

    /** 도입 훅. 필수. limit ? 대 fetch first ? rows only */
    @Test
    void 페이징은_어떤_SQL로_나가는가() {
        observe("1-paging", () -> em.createQuery(
                        "SELECT r FROM Reservation r WHERE r.theme.name = :name", Reservation.class)
                .setParameter("name", "공포")
                .setMaxResults(10)
                .getResultList());
    }

    /** 4-3 보강. 함수 형태인가 연산자 형태인가 */
    @Test
    void 문자열_연결은_함수인가_연산자인가() {
        observe("2-concat", () -> em.createQuery(
                        "SELECT concat(t.name, ' - ', s.name) FROM Reservation r JOIN r.theme t JOIN r.store s",
                        String.class)
                .getResultList());
    }

    /** 예비. 교재 표에 적힌 쿼리 그대로. 값이 파라미터로 나가므로 SQL에는 ?만 보인다 */
    @Test
    void 날짜_비교_파라미터() {
        observe("3-date-param", () -> em.createQuery(
                        "SELECT r FROM Reservation r WHERE r.date >= :from AND r.date < :to", Reservation.class)
                .setParameter("from", LocalDate.of(2026, 10, 1))
                .setParameter("to", LocalDate.of(2026, 11, 1))
                .getResultList());
    }

    /** 예비. 날짜 리터럴 표현을 보려면 값이 SQL 안에 박혀야 해서 JDBC 이스케이프 리터럴로 한 번 더 찍는다 */
    @Test
    void 날짜_리터럴은_어떻게_찍히는가() {
        observe("3-date-literal", () -> em.createQuery(
                        "SELECT r FROM Reservation r WHERE r.date >= {d '2026-10-01'} AND r.date < {d '2026-11-01'}",
                        Reservation.class)
                .getResultList());
    }

    /** 체감용. ReservationWaitDao의 ROW_NUMBER() OVER (PARTITION BY ...)를 HQL로 옮기면 어떻게 내려가는가 */
    @Test
    void 윈도_함수는_어떻게_내려가는가() {
        observe("4-window", () -> em.createQuery(
                        "SELECT w.id, row_number() over (partition by w.reservation.id order by w.createdAt) "
                                + "FROM ReservationWait w",
                        Object[].class)
                .getResultList());
    }

    /**
     * 갈라지는 지점 찾기 2번. Dialect가 끼어들 수 있는 세 지점을 지금 쓰는 Dialect가 각각 무엇으로 채우는지 찍는다.
     * 선언 클래스가 Dialect면 기본값 그대로, 하위 클래스면 그 Dialect가 직접 갈아끼운 것이다.
     * 두 DB만 본 결과라서 "Dialect 구현들이 주로 어디에 집중하는가"의 답 전체는 아니다.
     */
    @Test
    void Dialect가_끼어드는_지점() throws Exception {
        Dialect dialect = sessionFactory().getJdbcServices().getDialect();

        StringBuilder out = new StringBuilder("dialect = " + dialect.getClass().getName() + "\n");
        for (String hook : List.of("getHqlTranslator", "getSqmTranslatorFactory", "getSqlAstTranslatorFactory")) {
            Method method = dialect.getClass().getMethod(hook);
            Object value = method.invoke(dialect);
            out.append(hook).append("() = ")
                    .append(value == null ? "null" : value.getClass().getName())
                    .append("  (선언: ").append(method.getDeclaringClass().getName()).append(")\n");
        }

        System.out.print(out);
        write(OUT.resolve(dbDir()).resolve("0-dialect.txt"), out.toString());
    }

    /**
     * 갈라지는 지점 찾기 3번 보강. 2-concat의 덤프 두 개에 concat 표현식 자체가 찍히는지 먼저 본다.
     * 안 찍힌다면 덤프로는 concat이 어느 단계에서 갈렸는지 말할 수 없으니, 쿼리가 참조하는 함수 레지스트리를 직접 꺼내 찍는다.
     * 레지스트리를 누가 언제 채우는지는 hibernate-core 7.4.1 Dialect.initializeFunctionRegistry에서 확인한다.
     */
    @Test
    void concat은_무엇으로_등록돼_있는가() throws IOException {
        SqmFunctionDescriptor concat = sessionFactory().getQueryEngine()
                .getSqmFunctionRegistry()
                .findFunctionDescriptor("concat");

        String out = "concat = " + (concat == null ? "null" : concat.getClass().getName()) + "\n";
        System.out.print(out);
        write(OUT.resolve(dbDir()).resolve("2-concat").resolve("0-function.txt"), out);
    }

    private SessionFactoryImplementor sessionFactory() {
        return em.getEntityManagerFactory().unwrap(SessionFactoryImplementor.class);
    }

    private void observe(String name, Runnable query) {
        System.out.println("=== 여기부터: " + name + " ===");
        try (LayerCapture capture = LayerCapture.start()) {
            query.run();
            capture.writeTo(OUT.resolve(dbDir()).resolve(name));
        }
        System.out.println("=== 여기까지: " + name + " ===");
    }

    private static void write(Path file, String body) throws IOException {
        Files.createDirectories(file.getParent());
        Files.writeString(file, body, StandardCharsets.UTF_8);
    }
}
