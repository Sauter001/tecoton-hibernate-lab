package com.sauter001.hibernatepracticelab.domain.entity;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "spike_gen")
    @SequenceGenerator(name = "spike_gen", sequenceName = "spike_seq", allocationSize = 50)
    private Long id;

    public Long getId() {
        return id;
    }
}
