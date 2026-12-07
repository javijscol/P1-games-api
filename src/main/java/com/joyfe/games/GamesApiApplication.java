package com.joyfe.games;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class GamesApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(GamesApiApplication.class, args);
    }

}
