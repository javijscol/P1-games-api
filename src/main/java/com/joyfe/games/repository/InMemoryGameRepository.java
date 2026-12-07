package com.joyfe.games.repository;

import com.joyfe.games.model.Game;
import com.joyfe.games.model.Genre;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryGameRepository implements GameRepository {

    private final Map<Long, Game> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public List<Game> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Game> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Game save(Game game) {
        storage.put(game.id(), game);
        return game;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.remove(id) != null;
    }

    @Override
    public int count() {
        return storage.size();
    }

    @Override
    public List<Game> findByPlatformId(Long platformId) {
        return storage.values().stream()
                .filter(g -> g.platformId().equals(platformId))
                .toList();
    }

    @Override
    public List<Game> findByGenre(Genre genre) {
        return storage.values().stream()
                .filter(g -> g.genre() == genre)
                .toList();
    }
}
