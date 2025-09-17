package com.shodhacode.backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Submission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @ManyToOne(optional = false)
    @JoinColumn(name = "problem_id")
    @JsonBackReference
    private Problem problem;

    @ManyToOne(optional = false)
    @JoinColumn(name = "contest_id")
    @JsonBackReference
    private Contest contest;

    @Lob
    @Column(columnDefinition = "text")
    private String code;

    private String language;

    @Enumerated(EnumType.STRING)
    private SubmissionStatus status = SubmissionStatus.PENDING;

    private int score = 0;

    private LocalDateTime submittedAt;
    private LocalDateTime finishedAt;

    private Long runTimeMs;
    private Long memoryKb;

    @Lob
    private String output;

    @Lob
    private String error;

    @Lob
    @Column(columnDefinition = "text")
    private String perTestcaseJson;
}
