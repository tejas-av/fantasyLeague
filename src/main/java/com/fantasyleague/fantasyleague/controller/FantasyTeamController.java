package com.fantasyleague.fantasyleague.controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fantasyleague.fantasyleague.dto.CreateFantasyTeamRequest;
import com.fantasyleague.fantasyleague.dto.CreateFantasyTeamResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.fantasyleague.fantasyleague.service.FantasyTeamService;
import jakarta.validation.Valid;



@RestController
@RequestMapping("/fantasy-teams")


public class FantasyTeamController {
    private final FantasyTeamService fantasyTeamService;

    FantasyTeamController(FantasyTeamService fantasyTeamService){
        this.fantasyTeamService = fantasyTeamService;
    }
    @PostMapping
    public CreateFantasyTeamResponse teamCreate(@Valid @RequestBody CreateFantasyTeamRequest teamRequest){

        return fantasyTeamService.createTeam(teamRequest);
    }

    @GetMapping("/{fantasyTeamId}")
    public CreateFantasyTeamResponse getTeamById(@PathVariable String fantasyTeamId){
        return fantasyTeamService.getTeam(fantasyTeamId);
    }
}
