// Problem.java
package com.shodhacode.backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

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

    @Lob
    private String description;

    @Lob
    private String inputSample;

    @Lob
    private String outputSample;

    private int timeLimitSeconds = 2;   // per-test-case time limit
    private int memoryLimitMb = 256;    // memory limit for execution

    @ManyToOne(optional = false)
    @JoinColumn(name = "contest_id")
    @JsonBackReference
    private Contest contest;

    @OneToMany(mappedBy = "problem", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<TestCase> testCases = new ArrayList<>();
}
