package com.fantasyleague.fantasyleague.dto;
import com.fantasyleague.fantasyleague.model.Player;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CreateFantasyTeamRequest(
        @NotBlank
        String matchId,
        @NotEmpty
        List<String> playerIds,
        @NotBlank
        String captainId,
        @NotBlank
        String viceCaptainId
) {
}
