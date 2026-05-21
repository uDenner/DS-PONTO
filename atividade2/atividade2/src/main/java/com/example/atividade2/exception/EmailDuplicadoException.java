package com.example.atividade2.exception;

public class EmailDuplicadoException extends RuntimeException{
    public EmailDuplicadoException(String message){
        super(message);
    }
}
