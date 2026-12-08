package com.fantasyleague.fantasyleague.service;
import com.fantasyleague.fantasyleague.exception.BusinessValidationException;
import com.fantasyleague.fantasyleague.exception.PlayerNotFoundException;
import com.fantasyleague.fantasyleague.repository.PlayerRepository;
import com.fantasyleague.fantasyleague.model.Player;
import com.fantasyleague.fantasyleague.model.PlayerRole;
import com.fantasyleague.fantasyleague.dto.PlayerCreateRequest;
import com.fantasyleague.fantasyleague.dto.PlayerCreateResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@Service
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository){
        this.playerRepository = playerRepository;
    }

    public PlayerCreateResponse createPlayer(PlayerCreateRequest request){

        List<String> errors = new ArrayList<>();



        if (request.credits() == 0){
            errors.add("Credits cannot be 0");
        }

        if (!errors.isEmpty()) {
            throw new BusinessValidationException(errors);
        }


        String playerId =
                "PL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Player createPlayer = new Player(
                playerId,
                request.name(),
                request.teamCode(),
                request.role(),
                request.credits()
        );

        Player savedPlayer = playerRepository.save(createPlayer);

        return new PlayerCreateResponse(
                savedPlayer.getId(),
                savedPlayer.getName(),
                savedPlayer.getTeamCode(),
                savedPlayer.getRole(),
                savedPlayer.getCredits()
        );

    }


    public PlayerCreateResponse getPlayerById(String playerId){
        Player player = playerRepository.findById(playerId).orElseThrow( () -> new PlayerNotFoundException(playerId));
        return new PlayerCreateResponse(
                player.getId(),
                player.getName(),
                player.getTeamCode(),
                player.getRole(),
                player.getCredits()
        );

    }
}
