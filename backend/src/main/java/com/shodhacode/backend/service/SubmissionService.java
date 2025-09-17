package com.shodhacode.backend.service;

import com.shodhacode.backend.model.Submission;
import com.shodhacode.backend.dto.SubmissionRequest;

public interface SubmissionService {
    Submission createSubmission(SubmissionRequest request);
    Submission getSubmission(Long submissionId);
}
