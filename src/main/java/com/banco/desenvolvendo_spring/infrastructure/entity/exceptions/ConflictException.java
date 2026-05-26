package com.banco.desenvolvendo_spring.infrastructure.entity.exceptions;

public class ConflictException extends RuntimeException{ 
    public ConflictException(String mensagem) {
    super(mensagem);
    }

    public ConflictException(String mensagem, Throwable throwable){
    super(mensagem);
    }
}