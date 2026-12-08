package com.fantasyleague.fantasyleague.dto;

public record CreateFantasyTeamResponse(
        String fantasyTeamId,
        String matchId,
        int playerCount,
        String captainId,
        String viceCaptainId
) {
}