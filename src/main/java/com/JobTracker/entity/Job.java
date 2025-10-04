package com.JobTracker.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private UUID id;

    @Column(nullable = false)
    private String title;

    private String  description;
    private String employmentType;
    private String  salaryRange;
    private Date postedDate;

    @ManyToOne
    @JoinColumn(name="compony_id")
    private Company companyId;

    @OneToMany
    @JoinColumn(name="recruiter_id")
    private Recruiter recruiterId;

    @OneToMany(mappedBy = "jobId",cascade = CascadeType.ALL,orphanRemoval = true)
    List<JobApplication> jobApplications;
}
