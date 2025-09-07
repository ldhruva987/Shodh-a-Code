package com.shodhacode.backend.service;

import com.shodhacode.backend.dto.SubmissionRequest;
import com.shodhacode.backend.model.*;
import com.shodhacode.backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final ProblemRepository problemRepository;
    private final ContestRepository contestRepository;
    private final UserRepository userRepository;
    private final JudgeService judgeService;

    @Transactional
    public Submission createAndQueue(SubmissionRequest req) {
        User user = userRepository.findByUsername(req.getUsername())
                .orElseGet(() -> userRepository.save(User.builder().username(req.getUsername()).build()));

        Problem problem = problemRepository.findById(req.getProblemId())
                .orElseThrow(() -> new NoSuchElementException("Problem not found: " + req.getProblemId()));

        Contest contest = contestRepository.findById(req.getContestId())
                .orElseThrow(() -> new NoSuchElementException("Contest not found: " + req.getContestId()));

        Submission sub = Submission.builder()
                .user(user)
                .problem(problem)
                .contest(contest)
                .code(req.getCode())
                .language(req.getLanguage())
                .status("PENDING")
                .score(0)
                .build();

        sub = submissionRepository.save(sub);

        Long subId = sub.getId();
        new Thread(() -> runEvaluation(subId)).start();

        return sub;
    }

    public Optional<Submission> getSubmission(Long id) {
        return submissionRepository.findById(id);
    }

    private void runEvaluation(Long submissionId) {
        submissionRepository.findById(submissionId).ifPresent(sub -> {
            sub.setStatus("RUNNING");
            submissionRepository.save(sub);

            String result = judgeService.judgeMock(sub.getLanguage(), sub.getCode(), sub.getProblem());
            sub.setStatus(result);
            if ("ACCEPTED".equals(result)) {
                sub.setScore(100);
            }
            submissionRepository.save(sub);
        });
    }
}
