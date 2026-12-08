package com.fantasyleague.fantasyleague.dto;

import com.fantasyleague.fantasyleague.model.MatchStatus;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record MatchResponse(
        String id,
        String tournamentCode,
        String teamA,
        String teamB,
        MatchStatus status,
        LocalDateTime startTime,
        LocalDateTime endTime
) {
}
