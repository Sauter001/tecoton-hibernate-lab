package com.sauter001.hibernatepracticelab.golden;

import com.sauter001.hibernatepracticelab.domain.entity.Reservation;
import com.sauter001.hibernatepracticelab.domain.entity.SlotClaim;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

import java.time.LocalDate;
import java.util.Locale;
import java.util.function.Consumer;

/**
 * hibernate-build-v1 2.5의 지원 쿼리 열 개. minihb가 번역할 대상이자 골든 테스트의 입력이다.
 * 상속 전략에 따라 SQL이 바뀌는 8, 9번은 파일 이름에 현재 전략을 붙인다.
 */
public enum GoldenQuery {

    Q01("01", false, "SELECT r FROM Reservation r",
            (em) -> em.createQuery("SELECT r FROM Reservation r", Reservation.class)
                    .getResultList()),

    Q02("02", false, "SELECT r FROM Reservation r WHERE r.date = :date",
            (em) -> em.createQuery("SELECT r FROM Reservation r WHERE r.date = :date", Reservation.class)
                    .setParameter("date", Params.DATE)
                    .getResultList()),

    Q03("03", false, "SELECT r FROM Reservation r WHERE r.theme.name = :name",
            (em) -> em.createQuery("SELECT r FROM Reservation r WHERE r.theme.name = :name", Reservation.class)
                    .setParameter("name", Params.THEME_NAME)
                    .getResultList()),

    Q04("04", false, "SELECT r FROM Reservation r WHERE r.theme.name = :name AND r.date >= :from",
            (em) -> em.createQuery("SELECT r FROM Reservation r WHERE r.theme.name = :name AND r.date >= :from",
                            Reservation.class)
                    .setParameter("name", Params.THEME_NAME)
                    .setParameter("from", Params.DATE)
                    .getResultList()),

    Q05("05", false, "SELECT r FROM Reservation r WHERE r.date = :date (setMaxResults(10))",
            (em) -> em.createQuery("SELECT r FROM Reservation r WHERE r.date = :date", Reservation.class)
                    .setParameter("date", Params.DATE)
                    .setMaxResults(10)
                    .getResultList()),

    Q06("06", false, "SELECT r FROM Reservation r JOIN FETCH r.theme",
            (em) -> em.createQuery("SELECT r FROM Reservation r JOIN FETCH r.theme", Reservation.class)
                    .getResultList()),

    Q07("07", false, "SELECT r FROM Reservation r JOIN FETCH r.waitings",
            (em) -> em.createQuery("SELECT r FROM Reservation r JOIN FETCH r.waitings", Reservation.class)
                    .getResultList()),

    Q08("08", true, "SELECT c FROM SlotClaim c WHERE c.member.id = :id",
            (em) -> em.createQuery("SELECT c FROM SlotClaim c WHERE c.member.id = :id", SlotClaim.class)
                    .setParameter("id", Params.ID)
                    .getResultList()),

    Q09("09", true, "SELECT c FROM SlotClaim c WHERE TYPE(c) = SlotWaiting",
            (em) -> em.createQuery("SELECT c FROM SlotClaim c WHERE TYPE(c) = SlotWaiting", SlotClaim.class)
                    .getResultList()),

    Q10("10", false, "SELECT r.date, r.theme.name FROM Reservation r",
            (em) -> em.createQuery("SELECT r.date, r.theme.name FROM Reservation r", Object[].class)
                    .getResultList());

    private final String number;
    private final boolean inheritanceDependent;
    private final String jpql;
    private final Consumer<EntityManager> runner;

    GoldenQuery(String number, boolean inheritanceDependent, String jpql, Consumer<EntityManager> runner) {
        this.number = number;
        this.inheritanceDependent = inheritanceDependent;
        this.jpql = jpql;
        this.runner = runner;
    }

    public String jpql() {
        return jpql;
    }

    public void run(EntityManager em) {
        runner.accept(em);
    }

    /** 예: 01.sql, 08-single_table.sql */
    public String fileName() {
        if (!inheritanceDependent) {
            return number + ".sql";
        }
        return number + "-" + currentStrategy().name().toLowerCase(Locale.ROOT) + ".sql";
    }

    public static InheritanceType currentStrategy() {
        return SlotClaim.class.getAnnotation(Inheritance.class).strategy();
    }

    public static final class Params {
        public static final LocalDate DATE = LocalDate.of(2026, 10, 3);
        public static final String THEME_NAME = "공포";
        public static final Long ID = 1L;

        private Params() {
        }
    }
}
