package com.sauter001.hibernatepracticelab.domain.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reservation")
public class Reservation extends BaseEntity {

    private LocalDate date;   // 원본은 VARCHAR였다. 반드시 LocalDate로

    @ManyToOne(fetch = FetchType.LAZY)
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    private ReservationTime time;

    @ManyToOne(fetch = FetchType.LAZY)   // 실습 7에서 이 줄을 EAGER로 토글한다
    private Theme theme;

    @ManyToOne(fetch = FetchType.LAZY)
    private Store store;

    @OneToMany(mappedBy = "reservation")
    private List<ReservationWait> waitings = new ArrayList<>();

    protected Reservation() {}
}
