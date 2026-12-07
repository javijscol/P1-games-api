package com.joyfe.games.dto;

import com.joyfe.games.model.Genre;
import java.time.LocalDate;

public record GameRequest(
        String title,
        Genre genre,
        double price,
        LocalDate releaseDate,
        Long platformId
) { }
