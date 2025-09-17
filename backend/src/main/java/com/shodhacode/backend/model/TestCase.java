// TestCase.java
package com.shodhacode.backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestCase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    private String inputData;

    @Lob
    private String expectedOutput;

    private boolean hidden = false;

    @ManyToOne(optional = false)
    @JoinColumn(name = "problem_id")
    @JsonBackReference
    private Problem problem;

    private int points = 1;
}
