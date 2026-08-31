package com.sauter001.hibernatepracticelab.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalTime;

@Entity
@Table(name = "reservation_time")
public class ReservationTime extends BaseEntity {
    private LocalTime startAt;   // 원본은 VARCHAR였다. 반드시 LocalTime으로

    protected ReservationTime() {}
}
