package com.fantasyleague.fantasyleague.dto;

public record ErrorResponse (

    int status,
    String error,
    String message
){

}
