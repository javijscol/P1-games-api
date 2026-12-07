package com.joyfe.games.mapper;

import com.joyfe.games.dto.GameRequest;
import com.joyfe.games.dto.GameResponse;
import com.joyfe.games.model.Game;
import org.springframework.stereotype.Component;

@Component
public class GameMapper {

    public Game toModel(Long id, GameRequest request) {
        return new Game(
                id,
                request.title(),
                request.genre(),
                request.price(),
                request.releaseDate(),
                request.platformId()
        );
    }

    public GameResponse toResponse(Game game, String platformName) {
        return new GameResponse(
                game.id(),
                game.title(),
                game.genre(),
                game.price(),
                game.releaseDate(),
                game.platformId(),
                platformName
        );
    }
}
