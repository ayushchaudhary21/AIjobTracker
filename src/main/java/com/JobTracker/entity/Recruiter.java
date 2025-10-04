package com.JobTracker.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data

public class Recruiter {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    private String designation;

    @ManyToOne
    @JoinColumn(name="company_id")
    private Company companyId;

    @OneToOne
    @JoinColumn(name="user_id")
    private User userid;

    @OneToMany(mappedBy = "recruiterId",cascade = CascadeType.ALL,orphanRemoval = true)
    List<Job> jobsList;
}
