package com.joyfe.games.repository;

import com.joyfe.games.model.Game;
import com.joyfe.games.model.Genre;

import java.util.List;

public interface GameRepository extends Repository<Game, Long> {
    Long nextId();
    List<Game> findByPlatformId(Long platformId);
    List<Game> findByGenre(Genre genre);
}
