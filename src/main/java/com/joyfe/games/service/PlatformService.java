package com.joyfe.games.service;

import com.joyfe.games.dto.PlatformRequest;
import com.joyfe.games.dto.PlatformResponse;
import com.joyfe.games.exception.PlatformAlreadyExistsException;
import com.joyfe.games.exception.PlatformNotFoundException;
import com.joyfe.games.mapper.PlatformMapper;
import com.joyfe.games.model.Platform;
import com.joyfe.games.repository.PlatformRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlatformService {

    private final PlatformRepository platformRepository;
    private final PlatformMapper platformMapper;

    public PlatformService(PlatformRepository platformRepository, PlatformMapper platformMapper) {
        this.platformRepository = platformRepository;
        this.platformMapper = platformMapper;
    }

    public List<PlatformResponse> findAll() {
        return platformRepository.findAll().stream()
                .map(platformMapper::toResponse)
                .toList();
    }

    public PlatformResponse findById(Long id) {
        Platform platform = platformRepository.findById(id)
                .orElseThrow(() -> new PlatformNotFoundException(id));
        return platformMapper.toResponse(platform);
    }

    public PlatformResponse create(PlatformRequest request) {
        if (platformRepository.findByNameIgnoreCase(request.name()).isPresent()) {
            throw new PlatformAlreadyExistsException(request.name());
        }
        Long id = platformRepository.nextId();
        Platform platform = platformMapper.toModel(id, request);
        return platformMapper.toResponse(platformRepository.save(platform));
    }

    public PlatformResponse update(Long id, PlatformRequest request) {
        if (platformRepository.findById(id).isEmpty()) {
            throw new PlatformNotFoundException(id);
        }
        platformRepository.findByNameIgnoreCase(request.name())
                .filter(existing -> !existing.id().equals(id))
                .ifPresent(existing -> {
                    throw new PlatformAlreadyExistsException(request.name());
                });

        Platform updated = platformMapper.toModel(id, request);
        return platformMapper.toResponse(platformRepository.save(updated));
    }

    public void delete(Long id) {
        if (!platformRepository.deleteById(id)) {
            throw new PlatformNotFoundException(id);
        }
    }
}