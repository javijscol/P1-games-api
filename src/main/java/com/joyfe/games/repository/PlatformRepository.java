package com.joyfe.games.repository;

import com.joyfe.games.model.Platform;
import java.util.Optional;

public interface PlatformRepository extends Repository<Platform, Long> {
    Optional<Platform> findByNameIgnoreCase(String name);
    Long nextId();
}
