// ContestServiceImpl.java
package com.shodhacode.backend.service.Impl;

import com.shodhacode.backend.model.Contest;
import com.shodhacode.backend.dto.LeaderboardEntry;
import com.shodhacode.backend.model.Submission;
import com.shodhacode.backend.repository.ContestRepository;
import com.shodhacode.backend.repository.SubmissionRepository;
import com.shodhacode.backend.service.ContestService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ContestServiceImpl implements ContestService {

    private final ContestRepository contestRepository;
    private final SubmissionRepository submissionRepository;

    public ContestServiceImpl(ContestRepository contestRepository,
                              SubmissionRepository submissionRepository) {
        this.contestRepository = contestRepository;
        this.submissionRepository = submissionRepository;
    }

    @Override
    public Contest getContest(Long contestId) {
        return contestRepository.findById(contestId)
                .orElseThrow(() -> new RuntimeException("Contest not found with id: " + contestId));
    }

    @Override
    public List<LeaderboardEntry>  leaderboard(Long contestId){
        List<Submission> submissions = submissionRepository.findByContest_Id(contestId);

        Map<String, List<Submission>> byUser = submissions.stream()
                .collect(Collectors.groupingBy(Submission::getUsername));

        List<LeaderboardEntry> leaderboard = new ArrayList<>();

        for (Map.Entry<String, List<Submission>> entry : byUser.entrySet()) {
            String username = entry.getKey();
            List<Submission> userSubs = entry.getValue();

            Map<Long, Integer> bestScorePerProblem = new HashMap<>();

            for (Submission sub : userSubs) {
                Long problemId = sub.getProblem().getId();
                int score = sub.getScore() == 0 ? 0 : sub.getScore();

                bestScorePerProblem.put(problemId,
                        Math.max(bestScorePerProblem.getOrDefault(problemId, 0), score));
            }

            int totalScore = bestScorePerProblem.values().stream().mapToInt(Integer::intValue).sum();
            int problemsSolved = (int) bestScorePerProblem.values().stream()
                    .filter(score -> score > 0)
                    .count();

            leaderboard.add(new LeaderboardEntry(username, totalScore, problemsSolved));
        }
        leaderboard.sort(Comparator
                .comparingInt(LeaderboardEntry::getScore).reversed()
                .thenComparingInt(LeaderboardEntry::getProblemsSolved).reversed()
        );

        return leaderboard;
    }
}
