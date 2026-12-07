package com.joyfe.games.controller;

import com.joyfe.games.dto.GameResponse;
import com.joyfe.games.dto.PlatformRequest;
import com.joyfe.games.dto.PlatformResponse;
import com.joyfe.games.dto.PlatformStatsResponse;
import com.joyfe.games.service.GameService;
import com.joyfe.games.service.PlatformService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/platforms")
public class PlatformController {

    private final PlatformService platformService;
    private final GameService gameService;

    public PlatformController(PlatformService platformService, GameService gameService) {
        this.platformService = platformService;
        this.gameService = gameService;
    }

    @GetMapping
    public List<PlatformResponse> findAll() {
        return platformService.findAll();
    }

    @GetMapping("/{id}")
    public PlatformResponse findById(@PathVariable Long id) {
        return platformService.findById(id);
    }

    @GetMapping("/{id}/games")
    public List<GameResponse> findGamesByPlatformId(@PathVariable Long id) {
        return gameService.findByPlatformId(id);
    }

    @GetMapping("/{id}/stats")
    public PlatformStatsResponse getPlatformStats(@PathVariable Long id) {
        return gameService.getPlatformStats(id);
    }

    @PostMapping
    public ResponseEntity<PlatformResponse> create(@RequestBody PlatformRequest request) {
        PlatformResponse created = platformService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public PlatformResponse update(@PathVariable Long id, @RequestBody PlatformRequest request) {
        return platformService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        platformService.delete(id);
        return ResponseEntity.noContent().build();
    }
}