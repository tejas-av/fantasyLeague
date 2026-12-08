package com.fantasyleague.fantasyleague.controller;

import com.fantasyleague.fantasyleague.dto.MatchCreateRequest;
import com.fantasyleague.fantasyleague.dto.MatchResponse;
import com.fantasyleague.fantasyleague.repository.MatchRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.fantasyleague.fantasyleague.service.MatchService;

@RestController
@RequestMapping("/matches")

public class MatchController {

    private final MatchService matchService;

    public MatchController(MatchService matchService){
        this.matchService = matchService;
    }

    @PostMapping
    public MatchResponse createMatch(@Valid @RequestBody MatchCreateRequest request){

        return matchService.createMatch(request);

    }

    @GetMapping("/{matchId}")
    public MatchResponse getMatch(@PathVariable String matchId){

        return matchService.getMatch(matchId);

    }

}
