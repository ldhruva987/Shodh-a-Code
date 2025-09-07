package com.shodhacode.backend.service;

import com.shodhacode.backend.dto.LeaderboardEntry;
import com.shodhacode.backend.model.Contest;
import com.shodhacode.backend.model.Submission;
import com.shodhacode.backend.model.User;
import com.shodhacode.backend.repository.ContestRepository;
import com.shodhacode.backend.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContestService {
    private final ContestRepository contestRepository;
    private final SubmissionRepository submissionRepository;

    public Optional<Contest> getContest(Long contestId) {
        return contestRepository.findById(contestId);
    }

    public List<LeaderboardEntry> leaderboard(Long contestId) {
        List<Submission> subs = submissionRepository.findByContest_Id(contestId);

        Map<User, Integer> totals = new HashMap<>();
        for (Submission s : subs) {
            totals.merge(s.getUser(), s.getScore(), Integer::sum);
        }

        return totals.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                .map(e -> new LeaderboardEntry(e.getKey().getUsername(), e.getValue()))
                .collect(Collectors.toList());
    }
}
