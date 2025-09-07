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
        return contestService.getContest(contestId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{contestId}/leaderboard")
    public List<LeaderboardEntry> getLeaderboard(@PathVariable Long contestId) {
        return contestService.leaderboard(contestId);
    }
}
