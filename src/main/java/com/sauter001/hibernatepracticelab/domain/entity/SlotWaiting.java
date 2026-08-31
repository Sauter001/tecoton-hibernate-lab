package com.sauter001.hibernatepracticelab.domain.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "slot_waiting")
@DiscriminatorValue("WAITING")
public class SlotWaiting extends SlotClaim {

    private LocalDateTime createdAt;

    protected SlotWaiting() {
    }
}
