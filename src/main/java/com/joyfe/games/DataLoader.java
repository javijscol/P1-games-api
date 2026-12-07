package com.joyfe.games;

import com.joyfe.games.repository.GameRepository;
import com.joyfe.games.repository.PlatformRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final PlatformRepository platforms;
    private final GameRepository games;

    public DataLoader(PlatformRepository platforms, GameRepository games) {
        this.platforms = platforms;
        this.games = games;
    }

    @Override
    public void run(ApplicationArguments args) {
        SampleData.load(platforms, games);
        log.info("Datos de ejemplo cargados: {} plataformas y {} videojuegos", platforms.count(), games.count());
    }
}