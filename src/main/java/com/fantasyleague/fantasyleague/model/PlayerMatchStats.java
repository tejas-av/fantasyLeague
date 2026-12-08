package com.fantasyleague.fantasyleague.model;


import jakarta.persistence.*;

@Entity
@Table(name="player_match_stats")
public class PlayerMatchStats {


    @EmbeddedId
    private PlayerMatchStatsId id;

    @ManyToOne
    @MapsId("matchId")
    @JoinColumn(name="match_id")
    private Match match;

    @ManyToOne
    @MapsId("playerId")
    @JoinColumn(name="player_id")
    private Player player;

    private int runs;
    private int ballsFaced;
    private int fours;
    private int sixes;

    private int wickets;
    private int ballsBowled;
    private int runsConceded;
    private int maidens;

    private int catches;
    private int stumpings;
    private int runOuts;

    private boolean playerOfTheMatch;

    public int getRuns(){
        return runs;
    }
    public int getWickets(){
        return wickets;
    }
    public int getBallsBowled(){
        return ballsBowled;
    }
    public int getFours(){
        return fours;
    }
    public int getSixes(){
        return sixes;
    }
    public int getRunsConceded(){
        return runsConceded;
    }
    public int getMaidens(){
        return maidens;
    }
    public int getCatches(){
        return catches;
    }

    public int getRunOuts(){
        return runOuts;
    }
    public int getStumpings(){
        return stumpings;
    }
    public int getBallsFaced(){
        return  ballsFaced;
    }

    public boolean isPlayerOfTheMatch(){

        return playerOfTheMatch;
    }

    public PlayerMatchStats(
            int runs,
            int ballsFaced,
            int wickets,
            int ballsBowled,
            int runsConceded,
            int catches,
            int maidens,
            int runOuts,
            int stumpings,
            boolean playerOfTheMatch
    ) {
        this.runs = runs;
        this.ballsFaced = ballsFaced;
        this.wickets = wickets;
        this.ballsBowled = ballsBowled;
        this.runsConceded = runsConceded;
        this.catches = catches;
        this.maidens = maidens;
        this.runOuts = runOuts;
        this.stumpings = stumpings;
        this.playerOfTheMatch = playerOfTheMatch;
    }

    public PlayerMatchStats(){

    }

}
