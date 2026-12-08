package com.fantasyleague.fantasyleague.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="matches")

public class Match {


    @Id
    private String id;
    private String tournamentCode;
    private String teamA;
    private String teamB;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    @Enumerated(EnumType.STRING)
    private MatchStatus status;

    public Match(){

    }

    public Match(String id, String tournamentCode, String teamA, String teamB,
    LocalDateTime startTime, LocalDateTime endTime, MatchStatus status){
        this.id = id;
        this.tournamentCode = tournamentCode;
        this.teamA = teamA;
        this.teamB = teamB;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public String getId(){
        return id;
    }

    public String getTournamentCode(){
        return tournamentCode;
    }

    public String getTeamA(){
        return teamA;
    }

    public String getTeamB(){
        return teamB;
    }

    public MatchStatus getStatus(){
        return status;
    }

    public LocalDateTime getStartTime(){
        return startTime;
    }

    public LocalDateTime getEndTime(){
        return endTime;
    }

}
