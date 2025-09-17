package com.shodhacode.backend.service;

import com.shodhacode.backend.model.Submission;
import com.shodhacode.backend.dto.JudgeResult;

public interface JudgeService {
    JudgeResult runSubmission(Submission submission);
}
