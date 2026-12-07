package com.joyfe.games.repository;

import com.joyfe.games.model.Platform;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryPlatformRepository implements PlatformRepository {

    private final Map<Long, Platform> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public List<Platform> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Platform> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Platform save(Platform platform) {
        storage.put(platform.id(), platform);
        return platform;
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
    public Optional<Platform> findByNameIgnoreCase(String name) {
        return storage.values().stream()
                .filter(p -> p.name().equalsIgnoreCase(name))
                .findFirst();
    }
}