package com.joyfe.games.dto;

import com.joyfe.games.model.Genre;
import java.time.LocalDate;

public record GameResponse(
        Long id,
        String title,
        Genre genre,
        double price,
        LocalDate releaseDate,
        Long platformId,
        String platformName
) { }
