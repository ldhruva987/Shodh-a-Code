package com.shodhacode.backend.service;

import com.shodhacode.backend.model.Contest;
import com.shodhacode.backend.dto.LeaderboardEntry;

import java.util.List;

public interface ContestService {
    Contest getContest(Long contestId);
    List<LeaderboardEntry> leaderboard(Long contestId);
}
