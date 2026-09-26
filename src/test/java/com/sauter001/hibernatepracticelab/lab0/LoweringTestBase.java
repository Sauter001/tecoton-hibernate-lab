package com.sauter001.hibernatepracticelab.lab0;

import com.sauter001.hibernatepracticelab.domain.entity.Reservation;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;

/**
 * hibernate-labs-v3 실습 0. 쿼리는 여기 두고, 자식 클래스는 컨테이너만 갈아끼운다.
 * 환경 완료 기준(2.13): 로그에 SQM 덤프, SQL AST 덤프, 최종 SQL이 순서대로 찍힌다.
 */
abstract class LoweringTestBase {

    @PersistenceContext
    EntityManager em;

    @Test
    void 페이징_쿼리는_어떤_SQL로_나가는가() {
        System.out.println("=== 여기부터 ===");
        em.createQuery("SELECT r FROM Reservation r WHERE r.theme.name = :name", Reservation.class)
                .setParameter("name", "공포")
                .setMaxResults(10)
                .getResultList();
        System.out.println("=== 여기까지 ===");
    }
}
