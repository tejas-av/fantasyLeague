package com.fantasyleague.fantasyleague.dto;

import com.fantasyleague.fantasyleague.model.PlayerRole;

public record PlayerCreateResponse (
    String id,
    String name,
    String teamCode,
    PlayerRole role,
    double credits
){

}
