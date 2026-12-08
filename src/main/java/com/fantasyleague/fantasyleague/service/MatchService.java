package com.fantasyleague.fantasyleague.service;

import com.fantasyleague.fantasyleague.exception.BusinessValidationException;
import com.fantasyleague.fantasyleague.exception.MatchNotFoundException;
import org.springframework.stereotype.Service;
import com.fantasyleague.fantasyleague.model.MatchStatus;
import com.fantasyleague.fantasyleague.model.Match;
import com.fantasyleague.fantasyleague.repository.MatchRepository;
import com.fantasyleague.fantasyleague.dto.MatchCreateRequest;
import com.fantasyleague.fantasyleague.dto.MatchResponse;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service


public class MatchService {

    private final MatchRepository matchRepository;

    public MatchService( MatchRepository matchRepository){
        this.matchRepository = matchRepository;
    }

    public MatchResponse createMatch(MatchCreateRequest request){


        List<String> errors = new ArrayList<>();



        if (request.teamA() == request.teamB()){
            errors.add("Oppositions cannot be the same");
        }

        if (request.startTime().isBefore(LocalDateTime.now())){
            errors.add("Match start time cannot be in the past");
        }

        if (!errors.isEmpty()) {
            throw new BusinessValidationException(errors);
        }

        String matchId =
                "MT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Match match = new Match(
                matchId,
                request.tournamentCode(),
                request.teamA(),
                request.teamB(),
                request.startTime(),
                request.endTime(),
                request.status()
        );

        Match savedMatch = this.matchRepository.save(match);

        return new MatchResponse(
                savedMatch.getId(),
                savedMatch.getTournamentCode(),
                savedMatch.getTeamA(),
                savedMatch.getTeamB(),
                savedMatch.getStatus(),
                savedMatch.getStartTime(),
                savedMatch.getEndTime()
        );
    }

    public MatchResponse getMatch(String matchId){

        Match matchInfo = this.matchRepository.findById(matchId).orElseThrow(
                ()-> new MatchNotFoundException(matchId)
        );

        return new MatchResponse(
                matchInfo.getId(),
                matchInfo.getTournamentCode(),
                matchInfo.getTeamA(),
                matchInfo.getTeamB(),
                matchInfo.getStatus(),
                matchInfo.getStartTime(),
                matchInfo.getEndTime()
        );


    }


}
