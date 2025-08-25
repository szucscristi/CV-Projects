package com.pixelarchive.webservice.service;

import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.dto.GameDetailDTO;

import java.util.List;

public interface GameService {
    // game summary CRUD
    List<GameDTO> getTrendingGames(int size, int page, String ordering, String search);
    GameDTO createGame(GameDTO dto);
    GameDTO updateGame(GameDTO dto);
    void deleteGame(Long id);
    GameDTO getGameById(Long id);

    // **game details** CRUD
    GameDetailDTO getGameDetails(Long id);
    GameDetailDTO createGameDetail(GameDetailDTO dto);
    GameDetailDTO updateGameDetail(Long id, GameDetailDTO dto);
    void deleteGameDetail(Long id);
}
