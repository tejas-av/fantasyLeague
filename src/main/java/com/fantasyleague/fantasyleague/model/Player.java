package com.fantasyleague.fantasyleague.model;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="players")

public class Player {

    @Id
    private String id;

    private String name;

    private String teamCode;

    @Enumerated(EnumType.STRING)
    private PlayerRole role;

    private double credits;


    public Player(){

    }

    public Player(
            String id,
            String name,
            String teamCode,
            PlayerRole role,
            double credits
    ){
        this.id = id;
        this.name = name;
        this.teamCode = teamCode;
        this.role = role;
        this.credits = credits;
    }

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getTeamCode(){
        return teamCode;
    }

    public PlayerRole getRole(){
        return role;
    }

    public double getCredits(){
        return credits;
    }
}
