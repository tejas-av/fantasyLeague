package com.fantasyleague.fantasyleague.model;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="fantasy_teams")


public class FantasyTeam {

    @ManyToMany
    @JoinTable(
            name = "fantasy_team_players",
            joinColumns = @JoinColumn(name = "fantasy_team_id"),
            inverseJoinColumns = @JoinColumn(name = "player_id")
    )
    private List<Player> players = new ArrayList<>();



    @Id
    private String id;
    private String matchId;
    private String captainId;
    private String viceCaptainId;

    public FantasyTeam(){

    }

    public FantasyTeam(
            String id,
            String matchId,
            List<Player> players,
            String captainId,
            String viceCaptainId
    ){
        this.id = id;
        this.matchId = matchId;
        this.players = players;
        this.captainId = captainId;
        this.viceCaptainId = viceCaptainId;
    }

    public String getId(){
        return id;
    }

    public String getMatchId() {
        return matchId;
    }

    public String getCaptainId() {
        return captainId;
    }

    public List<Player> getPlayers(){
        return players;
    }

    public String getViceCaptainId(){
        return viceCaptainId;
    }
}
