package com.fantasyleague.fantasyleague.exception;

public class MatchNotFoundException extends RuntimeException{

    public MatchNotFoundException(String matchId){
        super("Match Not Found: " + matchId);
    }

}
