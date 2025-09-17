package com.shodhacode.backend.controller;

import com.shodhacode.backend.dto.SubmissionRequest;
import com.shodhacode.backend.model.Submission;
import com.shodhacode.backend.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    public ResponseEntity<Submission> submit(@RequestBody SubmissionRequest request) {
        Submission submission = submissionService.createSubmission(request);
        return ResponseEntity.ok(submission);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Submission> getSubmission(@PathVariable Long id) {
        Submission submission = submissionService.getSubmission(id);
        return ResponseEntity.ok(submission);
    }
}
