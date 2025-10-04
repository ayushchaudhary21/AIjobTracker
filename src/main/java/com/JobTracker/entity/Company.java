package com.JobTracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String  Address;

    @Column(nullable = false)
    private String  industry;

    private String website;

    @OneToMany(mappedBy = "companyId")
    private List<Recruiter> recruiter;

    @OneToMany(mappedBy = "companyId")
    List<Job>jobs;


}
