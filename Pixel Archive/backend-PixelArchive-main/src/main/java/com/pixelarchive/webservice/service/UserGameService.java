
package com.pixelarchive.webservice.service;

import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.model.GameStatus;

import java.util.List;

public interface UserGameService {
    void addToList(String username, Long gameId, GameStatus status);
    void removeFromList(String username, Long gameId, GameStatus status);
    List<GameDTO> getList(String username, GameStatus status);
}
