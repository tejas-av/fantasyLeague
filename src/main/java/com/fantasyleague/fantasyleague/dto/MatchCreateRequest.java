package com.fantasyleague.fantasyleague.dto;

import com.fantasyleague.fantasyleague.model.MatchStatus;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record MatchCreateRequest(

        @NotBlank
        String tournamentCode,
        @NotBlank
        String teamA,
        @NotBlank
        String teamB,
        MatchStatus status,
        LocalDateTime startTime,
        LocalDateTime endTime

) {
}
