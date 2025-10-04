package com.JobTracker.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data

public class Role {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private long id;

    @Column(nullable = false)
    private String roleNames;

    @ManyToMany(mappedBy ="roles")
    private Set<User> users=new HashSet<>();


}
