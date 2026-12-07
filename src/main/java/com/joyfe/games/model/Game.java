package com.joyfe.games.model;

import java.time.LocalDate;

public record Game(
        Long id,
        String title,
        Genre genre,
        double price,
        LocalDate releaseDate,
        Long platformId
) { }