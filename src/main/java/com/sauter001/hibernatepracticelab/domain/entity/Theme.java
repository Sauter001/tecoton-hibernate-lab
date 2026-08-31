package com.sauter001.hibernatepracticelab.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "theme")
public class Theme extends BaseEntity {
    private String name;
    private String description;

    protected Theme() {}
}
