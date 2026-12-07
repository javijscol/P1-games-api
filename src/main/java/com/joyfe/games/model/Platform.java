package com.joyfe.games.model;

public record Platform(
        Long id,
        String name,
        String company,
        int releaseYear,
        PlatformType type,
        boolean active
) { }
