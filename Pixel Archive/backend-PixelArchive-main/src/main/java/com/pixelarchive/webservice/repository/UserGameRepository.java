
package com.pixelarchive.webservice.repository;

import com.pixelarchive.webservice.entity.UserGame;
import com.pixelarchive.webservice.model.GameStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserGameRepository extends JpaRepository<UserGame, Long> {
    List<UserGame> findByUsernameAndStatus(String username, GameStatus status);
    Optional<UserGame> findByUsernameAndGameIdAndStatus(String username, Long gameId, GameStatus status);
    void deleteByUsernameAndGameIdAndStatus(String username, Long gameId, GameStatus status);
}
