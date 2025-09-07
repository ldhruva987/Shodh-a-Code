package com.shodhacode.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Problem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    @Lob
    private String inputSample;

    @Lob
    private String outputSample;

    @ManyToOne(optional = false)
    @JoinColumn(name = "contest_id")
    private Contest contest;
}
