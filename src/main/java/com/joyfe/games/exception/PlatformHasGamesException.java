package com.joyfe.games.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class PlatformHasGamesException extends RuntimeException {
    public PlatformHasGamesException(Long id) {
        super("No se puede borrar la plataforma con id " + id + " porque tiene videojuegos asociados");
    }
}
