
package com.pixelarchive.webservice.service.impl;

import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.entity.UserGame;
import com.pixelarchive.webservice.model.GameStatus;
import com.pixelarchive.webservice.repository.UserGameRepository;
import com.pixelarchive.webservice.service.GameService;
import com.pixelarchive.webservice.service.UserGameService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserGameServiceImpl implements UserGameService {

    private final UserGameRepository repo;
    private final GameService gameService;

    public UserGameServiceImpl(UserGameRepository repo, GameService gameService) {
        this.repo = repo;
        this.gameService = gameService;
    }

    @Override
    @Transactional
    public void addToList(String username, Long gameId, GameStatus status) {
        if (repo.findByUsernameAndGameIdAndStatus(username, gameId, status).isEmpty()) {
            UserGame ug = new UserGame();
            ug.setUsername(username);
            ug.setGameId(gameId);
            ug.setStatus(status);
            repo.save(ug);
        }
    }

    @Override
    @Transactional
    public void removeFromList(String username, Long gameId, GameStatus status) {
        repo.deleteByUsernameAndGameIdAndStatus(username, gameId, status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GameDTO> getList(String username, GameStatus status) {
        return repo.findByUsernameAndStatus(username, status).stream()
                .map(ug -> gameService.getGameById(ug.getGameId()))
                .filter(dto -> dto != null)
                .collect(Collectors.toList());
    }
}
