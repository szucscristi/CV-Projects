
package com.pixelarchive.webservice.service.impl;

import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.dto.GameDetailDTO;
import com.pixelarchive.webservice.entity.GameDetailEntity;
import com.pixelarchive.webservice.entity.GameEntity;
import com.pixelarchive.webservice.converter.GameConverter;
import com.pixelarchive.webservice.repository.GameDetailRepository;
import com.pixelarchive.webservice.repository.GameRepository;
import com.pixelarchive.webservice.service.GameService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GameServiceImpl implements GameService {

    private final GameRepository        gameRepo;
    private final GameDetailRepository  detailRepo;
    private final GameConverter         converter;

    public GameServiceImpl(GameRepository gameRepo,
                           GameDetailRepository detailRepo,
                           GameConverter converter) {
        this.gameRepo   = gameRepo;
        this.detailRepo = detailRepo;
        this.converter  = converter;
    }

    // --- game summary ---

    @Override
    public List<GameDTO> getTrendingGames(int size, int page, String ordering, String search) {
        Sort sort = Sort.unsorted();
        if (ordering != null && !ordering.isBlank()) {
            boolean desc = ordering.startsWith("-");
            String prop = desc ? ordering.substring(1) : ordering;
            sort = Sort.by(desc ? Sort.Direction.DESC : Sort.Direction.ASC, prop);
        }
        Pageable pg = PageRequest.of(page - 1, size, sort);
        Page<GameEntity> ents = (search != null && !search.isBlank())
                ? gameRepo.findByNameContainingIgnoreCase(search.trim(), pg)
                : gameRepo.findAll(pg);

        return ents.stream()
                .map(converter::convertFromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public GameDTO createGame(GameDTO dto) {
        GameEntity ent = converter.convertToEntity(dto);
        GameEntity saved = gameRepo.save(ent);
        return converter.convertFromEntity(saved);
    }

    @Override
    public GameDTO updateGame(GameDTO dto) {
        GameEntity ent = gameRepo.findById(dto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Game not found"));
        ent.setName(dto.getName());
        ent.setBackgroundImage(dto.getBackgroundImage());
        ent.setRating(dto.getRating());
        ent.setReleased(dto.getReleased());
        return converter.convertFromEntity(gameRepo.save(ent));
    }

    @Override
    public void deleteGame(Long id) {
        gameRepo.deleteById(id);
    }

    @Override
    public GameDTO getGameById(Long id) {
        return gameRepo.findById(id)
                .map(converter::convertFromEntity)
                .orElseThrow(() -> new EntityNotFoundException("Game not found"));
    }

    // --- game details ---

    @Override
    public GameDetailDTO getGameDetails(Long id) {
        GameDetailEntity ent = detailRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Detail not found"));
        return converter.convertDetailEntityToDto(ent);
    }

    @Override
    public GameDetailDTO createGameDetail(GameDetailDTO dto) {
        GameDetailEntity ent = converter.convertDetailDtoToEntity(dto);
        GameDetailEntity saved = detailRepo.save(ent);
        return converter.convertDetailEntityToDto(saved);
    }


    @Override
    public GameDetailDTO updateGameDetail(Long id, GameDetailDTO dto) {
        dto.setId(id);
        GameDetailEntity ent = converter.convertDetailDtoToEntity(dto);
        GameDetailEntity saved = detailRepo.save(ent);
        return converter.convertDetailEntityToDto(saved);
    }


    @Override
    public void deleteGameDetail(Long id) {
        detailRepo.deleteById(id);
    }
}
