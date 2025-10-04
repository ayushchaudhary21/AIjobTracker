package com.JobTracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="candidate_profile")
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String firstname;

    private String lastname;

    @Column(length = 10,unique = true)
    private String contact;

    private int experience;

    private  String location;

    private String education;

    @OneToOne
    @JoinColumn(name="user_id")
    private User userid;

    @OneToMany(mappedBy ="candidate",cascade = CascadeType.ALL)
    List<Resume> resumes;
}
