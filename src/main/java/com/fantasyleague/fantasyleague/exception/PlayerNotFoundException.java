package com.fantasyleague.fantasyleague.exception;

public class PlayerNotFoundException extends RuntimeException{

    public PlayerNotFoundException(String playerId){
        super("Player Not Found: " + playerId);
    }

}
