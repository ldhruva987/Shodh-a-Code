package com.shodhacode.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JudgeResult {
    private String status;
    private String output;
    private String error;
    private String perTestcaseJson;
}
