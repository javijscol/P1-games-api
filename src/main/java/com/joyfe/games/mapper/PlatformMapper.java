package com.joyfe.games.mapper;

import com.joyfe.games.dto.PlatformRequest;
import com.joyfe.games.dto.PlatformResponse;
import com.joyfe.games.model.Platform;
import org.springframework.stereotype.Component;

@Component
public class PlatformMapper {

    public Platform toModel(Long id, PlatformRequest request) {
        return new Platform(
                id,
                request.name(),
                request.company(),
                request.releaseYear(),
                request.type(),
                request.active()
        );
    }

    public PlatformResponse toResponse(Platform platform) {
        return new PlatformResponse(
                platform.id(),
                platform.name(),
                platform.company(),
                platform.releaseYear(),
                platform.type(),
                platform.active()
        );
    }
}