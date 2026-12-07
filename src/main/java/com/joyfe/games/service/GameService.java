package com.joyfe.games.service;

import com.joyfe.games.dto.GameRequest;
import com.joyfe.games.dto.GameResponse;
import com.joyfe.games.exception.GameNotFoundException;
import com.joyfe.games.exception.InvalidGameDataException;
import com.joyfe.games.exception.PlatformNotFoundException;
import com.joyfe.games.mapper.GameMapper;
import com.joyfe.games.model.Game;
import com.joyfe.games.model.Genre;
import com.joyfe.games.model.Platform;
import com.joyfe.games.repository.GameRepository;
import com.joyfe.games.repository.PlatformRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final PlatformRepository platformRepository;
    private final GameMapper gameMapper;

    public GameService(GameRepository gameRepository,
                       PlatformRepository platformRepository,
                       GameMapper gameMapper) {
        this.gameRepository = gameRepository;
        this.platformRepository = platformRepository;
        this.gameMapper = gameMapper;
    }

    public List<GameResponse> findAll(Genre genre) {
        List<Game> games = (genre == null)
                ? gameRepository.findAll()
                : gameRepository.findByGenre(genre);

        return games.stream()
                .map(this::toResponseWithPlatformName)
                .toList();
    }

    public GameResponse findById(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new GameNotFoundException(id));
        return toResponseWithPlatformName(game);
    }

    public List<GameResponse> findByPlatformId(Long platformId) {
        Platform platform = platformRepository.findById(platformId)
                .orElseThrow(() -> new PlatformNotFoundException(platformId));

        return gameRepository.findByPlatformId(platformId).stream()
                .map(game -> gameMapper.toResponse(game, platform.name()))
                .toList();
    }

    public GameResponse create(GameRequest request) {
        if (request.price() < 0) {
            throw new InvalidGameDataException("El precio del videojuego no puede ser negativo");
        }
        if (request.releaseDate() != null && request.releaseDate().isAfter(LocalDate.now())) {
            throw new InvalidGameDataException("La fecha de lanzamiento no puede ser futura");
        }

        Platform platform = platformRepository.findById(request.platformId())
                .orElseThrow(() -> new PlatformNotFoundException(request.platformId()));

        Long id = gameRepository.nextId();
        Game game = gameMapper.toModel(id, request);
        Game saved = gameRepository.save(game);
        return gameMapper.toResponse(saved, platform.name());
    }

    public void delete(Long id) {
        if (!gameRepository.deleteById(id)) {
            throw new GameNotFoundException(id);
        }
    }

    private GameResponse toResponseWithPlatformName(Game game) {
        String platformName = platformRepository.findById(game.platformId())
                .map(Platform::name)
                .orElse("Desconocida");
        return gameMapper.toResponse(game, platformName);
    }
}
