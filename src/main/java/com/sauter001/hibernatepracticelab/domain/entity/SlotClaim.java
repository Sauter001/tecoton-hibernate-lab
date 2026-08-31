package com.sauter001.hibernatepracticelab.domain.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "slot_claim")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)   // 실습 4에서 이 한 줄만 바꾼다
@DiscriminatorColumn(name = "claim_type")
public abstract class SlotClaim extends BaseEntity {

    private LocalDate date;

    @ManyToOne(fetch = FetchType.LAZY) private Member member;
    @ManyToOne(fetch = FetchType.LAZY) private Theme theme;
    @ManyToOne(fetch = FetchType.LAZY) private ReservationTime time;
    @ManyToOne(fetch = FetchType.LAZY) private Store store;

    protected SlotClaim() {}
}
