package com.fantasyleague.fantasyleague.service;

import com.fantasyleague.fantasyleague.controller.FantasyTeamController;
import com.fantasyleague.fantasyleague.dto.CreateFantasyTeamRequest;
import com.fantasyleague.fantasyleague.dto.CreateFantasyTeamResponse;
import com.fantasyleague.fantasyleague.exception.BusinessValidationException;
import com.fantasyleague.fantasyleague.model.FantasyTeam;
import com.fantasyleague.fantasyleague.model.Player;
import com.fantasyleague.fantasyleague.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import com.fantasyleague.fantasyleague.repository.FantasyTeamRepository;
import com.fantasyleague.fantasyleague.exception.FantasyTeamNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service

public class FantasyTeamService {
    private final FantasyTeamRepository fantasyTeamRepository;
    private final PlayerRepository playerRepository;
    public FantasyTeamService(FantasyTeamRepository fantasyTeamRepository, PlayerRepository playerRepository){
        this.fantasyTeamRepository = fantasyTeamRepository;
        this.playerRepository = playerRepository;
    }

    public CreateFantasyTeamResponse createTeam(CreateFantasyTeamRequest request){
        List<String> errors = new ArrayList<>();

        if (request.playerIds().size() < 3) {
            errors.add("Select the designated number of players : 3");
        }

        if (request.captainId().equals(request.viceCaptainId())) {
            errors.add("Captain and vice-captain must be different");
        }

        if (!request.playerIds().contains(request.captainId())) {
            errors.add("Captain must be part of the selected players");
        }

        if (!request.playerIds().contains(request.viceCaptainId())) {
            errors.add("Vice-captain must be part of the selected players");
        }



        String fantasyTeamId =
                "FT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        List<Player> players =
                playerRepository.findAllById(request.playerIds());

        if (players.size() != request.playerIds().size()) {
            errors.add("One or more players do not exist");
        }


        Set<String> foundIds = players.stream().map(Player::getId).collect(Collectors.toSet());
        List<String> missingIds = request.playerIds().stream().filter(id->!foundIds.contains(id)).collect(Collectors.toSet()).stream().toList();

        if(!missingIds.isEmpty()){
            errors.add("Missing Players :"+ missingIds);
        }

        if (!errors.isEmpty()) {
            throw new BusinessValidationException(errors);
        }

        FantasyTeam team = new FantasyTeam(
                fantasyTeamId,
                request.matchId(),
                players,
                request.captainId(),
                request.viceCaptainId()
        );

        FantasyTeam savedTeam = fantasyTeamRepository.save(team);



        return new CreateFantasyTeamResponse(
                savedTeam.getId(),
                savedTeam.getMatchId(),
                savedTeam.getPlayers().size(),
                savedTeam.getCaptainId(),
                savedTeam.getViceCaptainId()
        );
    }

    public CreateFantasyTeamResponse getTeam(String teamId){

        FantasyTeam teamInfo = fantasyTeamRepository.findById(teamId).orElseThrow(
                () -> new FantasyTeamNotFoundException(teamId)
        );

        return new CreateFantasyTeamResponse(
                teamInfo.getId(),
                teamInfo.getMatchId(),
                teamInfo.getPlayers().size(),
                teamInfo.getCaptainId(),
                teamInfo.getCaptainId()
        );
    }

}
