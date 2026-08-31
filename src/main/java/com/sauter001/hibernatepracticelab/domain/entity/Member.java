package com.sauter001.hibernatepracticelab.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "member")
public class Member extends BaseEntity {
    private String name;

    @Enumerated(EnumType.STRING)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    private Store store;   // 매니저인 경우만 채운다. nullable

    protected Member() {}
    
}
