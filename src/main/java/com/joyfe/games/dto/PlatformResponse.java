package com.joyfe.games.dto;

import com.joyfe.games.model.PlatformType;

public record PlatformResponse(
        Long id,
        String name,
        String company,
        int releaseYear,
        PlatformType type,
        boolean active
) { }
