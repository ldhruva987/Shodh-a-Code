package com.shodhacode.backend.service.Impl;

import com.shodhacode.backend.dto.JudgeResult;
import com.shodhacode.backend.dto.SubmissionRequest;
import com.shodhacode.backend.model.Contest;
import com.shodhacode.backend.model.Problem;
import com.shodhacode.backend.model.Submission;
import com.shodhacode.backend.model.SubmissionStatus;
import com.shodhacode.backend.repository.ContestRepository;
import com.shodhacode.backend.repository.SubmissionRepository;
import com.shodhacode.backend.repository.ProblemRepository;
import com.shodhacode.backend.service.JudgeService;
import com.shodhacode.backend.service.SubmissionService;
import com.sun.tools.jconsole.JConsoleContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final ContestRepository contestRepository;
    private final ProblemRepository problemRepository;
    private final JudgeService judgeService;

    public SubmissionServiceImpl(SubmissionRepository submissionRepository,
                                 ContestRepository contestRepository,
                                 ProblemRepository problemRepository,
                                 JudgeService judgeService) {
        this.submissionRepository = submissionRepository;
        this.contestRepository = contestRepository;
        this.problemRepository = problemRepository;
        this.judgeService = judgeService;
    }

    @Override
    public Submission createSubmission(SubmissionRequest request) {

        Contest contest = contestRepository.findById(request.getContestId())
                .orElseThrow(() -> new RuntimeException("Contest not found"));
        Problem problem = problemRepository.findById(request.getProblemId())
                .orElseThrow(() -> new RuntimeException("Problem not found"));

        Submission submission = Submission.builder()
                .username(request.getUsername())
                .contest(contest)
                .problem(problem)
                .code(request.getCode())
                .language(request.getLanguage())
                .status(SubmissionStatus.PENDING)
                .submittedAt(LocalDateTime.now())
                .build();

        submission = submissionRepository.save(submission);

        JudgeResult result = judgeService.runSubmission(submission);

        submission.setStatus(SubmissionStatus.valueOf(result.getStatus()));
        submission.setOutput(result.getOutput());
        submission.setError(result.getError());

        return submissionRepository.save(submission);
    }

    @Override
    public Submission getSubmission(Long submissionId) {
        return submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
    }
}
