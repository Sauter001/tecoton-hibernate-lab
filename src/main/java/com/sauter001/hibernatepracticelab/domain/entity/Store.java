package com.sauter001.hibernatepracticelab.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "store")
public class Store extends BaseEntity {
    private String name;

    protected Store() {}
}

