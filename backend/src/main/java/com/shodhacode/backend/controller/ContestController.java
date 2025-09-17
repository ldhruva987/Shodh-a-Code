package com.shodhacode.backend.controller;

import com.shodhacode.backend.dto.LeaderboardEntry;
import com.shodhacode.backend.model.Contest;
import com.shodhacode.backend.service.ContestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contests")
@RequiredArgsConstructor
public class ContestController {
    private final ContestService contestService;

    @GetMapping("/{contestId}")
    public ResponseEntity<Contest> getContest(@PathVariable Long contestId) {
        try {
            Contest contest = contestService.getContest(contestId);
            return ResponseEntity.ok(contest);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping("/{contestId}/leaderboard")
    public List<LeaderboardEntry> getLeaderboard(@PathVariable Long contestId) {
        return contestService.leaderboard(contestId);
    }
}
