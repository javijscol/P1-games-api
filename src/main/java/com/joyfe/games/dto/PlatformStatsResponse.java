package com.joyfe.games.dto;

import com.joyfe.games.model.Genre;
import java.util.Map;

public record PlatformStatsResponse(
        Long platformId,
        String platformName,
        long totalGames,
        double averagePrice,
        double maxPrice,
        Map<Genre, Long> gamesByGenre
) { }
