package com.joyfe.games.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class PlatformAlreadyExistsException extends RuntimeException{
    public PlatformAlreadyExistsException(String name){
        super("Ya existe una plataforma con el nombre: " + name);
    }
}
