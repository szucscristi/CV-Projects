// src/main/java/com/pixelarchive/webservice/repository/StatsRepository.java
package com.pixelarchive.webservice.repository;

import com.pixelarchive.webservice.dto.GameCountStat;
import com.pixelarchive.webservice.entity.UserGame;
import com.pixelarchive.webservice.model.GameStatus;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
public interface StatsRepository extends JpaRepository<UserGame, Long> {

    @Query("""
      select new com.pixelarchive.webservice.dto.GameCountStat(g.name, count(distinct ug.username))
      from UserGame ug
      join GameEntity g on ug.gameId = g.id
      where ug.status = :status
        and function('YEAR',  ug.createdAt) = :year
        and function('MONTH', ug.createdAt) = :month
      group by ug.gameId, g.name
      order by count(distinct ug.username) desc
    """)
    List<GameCountStat> countByGameAndStatusInMonth(
            @Param("status") GameStatus status,
            @Param("year")   int year,
            @Param("month")  int month
    );
}
