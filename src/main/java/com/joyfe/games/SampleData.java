package com.joyfe.games;

import com.joyfe.games.model.Game;
import com.joyfe.games.model.Genre;
import com.joyfe.games.model.Platform;
import com.joyfe.games.model.PlatformType;
import com.joyfe.games.repository.GameRepository;
import com.joyfe.games.repository.PlatformRepository;

import java.time.LocalDate;

public final class SampleData {

    private SampleData() {
    }

    public static void load(PlatformRepository platforms, GameRepository games) {
        Platform steam = platforms.save(new Platform(platforms.nextId(), "Steam", "Valve", 2003, PlatformType.PC, true));
        Platform ps5 = platforms.save(new Platform(platforms.nextId(), "PlayStation 5", "Sony", 2020, PlatformType.CONSOLE, true));
        Platform switchConsole = platforms.save(new Platform(platforms.nextId(), "Nintendo Switch", "Nintendo", 2017, PlatformType.CONSOLE, true));
        Platform xbox = platforms.save(new Platform(platforms.nextId(), "Xbox Series X", "Microsoft", 2020, PlatformType.CONSOLE, true));
        platforms.save(new Platform(platforms.nextId(), "Google Stadia", "Google", 2019, PlatformType.CLOUD, false));

        games.save(new Game(games.nextId(), "Counter-Strike 2", Genre.ACTION, 0.0, LocalDate.of(2023, 9, 27), steam.id()));
        games.save(new Game(games.nextId(), "Baldur's Gate 3", Genre.RPG, 59.99, LocalDate.of(2023, 8, 3), steam.id()));
        games.save(new Game(games.nextId(), "Civilization VI", Genre.STRATEGY, 29.99, LocalDate.of(2016, 10, 21), steam.id()));
        games.save(new Game(games.nextId(), "God of War Ragnarok", Genre.ACTION, 69.99, LocalDate.of(2022, 11, 9), ps5.id()));
        games.save(new Game(games.nextId(), "EA Sports FC 25", Genre.SPORTS, 79.99, LocalDate.of(2024, 9, 27), ps5.id()));
        games.save(new Game(games.nextId(), "The Legend of Zelda: Tears of the Kingdom", Genre.RPG, 69.99, LocalDate.of(2023, 5, 12), switchConsole.id()));
        games.save(new Game(games.nextId(), "Hollow Knight", Genre.INDIE, 14.99, LocalDate.of(2018, 6, 12), switchConsole.id()));
        games.save(new Game(games.nextId(), "Halo Infinite", Genre.ACTION, 59.99, LocalDate.of(2021, 12, 8), xbox.id()));
    }
}