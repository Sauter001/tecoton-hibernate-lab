package com.sauter001.hibernatepracticelab.domain.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "slot_reservation")
@DiscriminatorValue("RESERVATION")
public class SlotReservation extends SlotClaim {
    protected SlotReservation() {}
}
