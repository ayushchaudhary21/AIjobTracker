package com.JobTracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="user_table")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(nullable = false,unique = true)
    private String username;

    @Column(nullable = false,unique = true)
    private String userName;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false,length = 100)
    private String password;

    private LocalDateTime createAt;

    private LocalDateTime updateAt;

    @ManyToMany
     @JoinTable(
             name="user_roles",
             joinColumns=@JoinColumn(name = "user_id"),
             inverseJoinColumns = @JoinColumn(name = "role_id")
     )
    Set<Role> roles =new HashSet<>();

    @OneToOne(mappedBy = "userid",cascade = CascadeType.ALL)
    private Candidate candidate;

    @OneToOne(mappedBy = "userid",cascade = CascadeType.ALL)
    private Recruiter recruiter;
}
