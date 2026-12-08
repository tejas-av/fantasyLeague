package com.fantasyleague.fantasyleague.controller;
import com.fantasyleague.fantasyleague.model.Player;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.fantasyleague.fantasyleague.dto.PlayerCreateRequest;
import com.fantasyleague.fantasyleague.dto.PlayerCreateResponse;
import com.fantasyleague.fantasyleague.service.PlayerService;

@RestController
@RequestMapping("/players")

public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService ){
        this.playerService = playerService;
    }


    @PostMapping
    public PlayerCreateResponse createPlayer(@Valid @RequestBody PlayerCreateRequest player){

        PlayerCreateResponse savedPlayer = playerService.createPlayer(player);
        return savedPlayer;

    }

    @GetMapping("/{playerId}")
    public PlayerCreateResponse getPlayer(@PathVariable String playerId){

        return playerService.getPlayerById(playerId);
    }
}
