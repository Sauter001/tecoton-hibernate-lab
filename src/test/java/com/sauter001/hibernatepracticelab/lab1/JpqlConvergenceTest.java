package com.sauter001.hibernatepracticelab.lab1;

import com.sauter001.hibernatepracticelab.domain.entity.Reservation;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.mysql.MySQLContainer;

import java.util.List;

@Slf4j
@SpringBootTest
@Testcontainers
@Transactional
class JpqlConvergenceTest {
    @Container
    @ServiceConnection
    static MySQLContainer mysql = new MySQLContainer("mysql:8.4");

    @PersistenceContext
    EntityManager em;

    @Test
    void doConvergence() {
        // 경로 A: HQL 문자열
        log.info("경로 A: HQL 문자열");
        em.createQuery("SELECT r FROM Reservation r WHERE r.store.id = :storeId",
                        Reservation.class)
                .setParameter("storeId", 1L)
                .getResultList();

        // 경로 B: Criteria API
        log.info("경로 B: Criteria API");
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Reservation> cq = cb.createQuery(Reservation.class);
        Root<Reservation> r = cq.from(Reservation.class);
        cq.select(r).where(cb.equal(r.get("store").get("id"), 1L));
        em.createQuery(cq).getResultList();

        // 경로 C: Spring Data 메서드 이름
        log.info("경로 C: Spring Data 메소드 이름");
        ReservationRepository repository =
                new JpaRepositoryFactory(em).getRepository(ReservationRepository.class);
        repository.findByStoreId(1L);
    }

    interface ReservationRepository extends JpaRepository<Reservation, Long> {
        List<Reservation> findByStoreId(Long id);
    }
}
