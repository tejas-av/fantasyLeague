package com.fantasyleague.fantasyleague.dto;
import com.fantasyleague.fantasyleague.model.PlayerRole;
import jakarta.validation.constraints.NotBlank;

public record PlayerCreateRequest (
        @NotBlank
    String name,
    @NotBlank
    String teamCode,
    PlayerRole role,
    double credits
){

}
