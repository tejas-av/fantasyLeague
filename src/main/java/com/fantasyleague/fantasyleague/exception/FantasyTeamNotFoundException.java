package com.fantasyleague.fantasyleague.exception;

public class FantasyTeamNotFoundException extends RuntimeException{

    public FantasyTeamNotFoundException(String fantasyTeamId){
        super("Fantasy Team Not Found: " + fantasyTeamId);
    }

}
