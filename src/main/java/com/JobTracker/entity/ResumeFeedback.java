package com.JobTracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class ResumeFeedback {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String feedbackResponse;

    private String createdBy;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name="resume_id")
    private Resume resume;


}
