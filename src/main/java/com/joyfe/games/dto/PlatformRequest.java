package com.joyfe.games.dto;

import com.joyfe.games.model.PlatformType;

public record PlatformRequest(
        String name,
        String company,
        int releaseYear,
        PlatformType type,
        boolean active
) { }
