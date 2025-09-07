package com.shodhacode.backend.dto;

import lombok.Data;

@Data
public class SubmissionRequest {
    private String username;
    private Long contestId;
    private Long problemId;
    private String code;
    private String language;
}
