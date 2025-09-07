package com.shodhacode.backend.service;

import com.shodhacode.backend.model.Problem;
import org.springframework.stereotype.Service;

@Service
public class JudgeService {

    // Mock judge: accepts Java solutions containing "System.out.print"
    public String judgeMock(String language, String code, Problem problem) {
        if (code != null && code.contains("System.out.print")) {
            return "ACCEPTED";
        }
        return "WRONG_ANSWER";
    }
}
