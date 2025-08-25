package com.pixelarchive.webservice.repository;

import com.pixelarchive.webservice.entity.GameEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<GameEntity, Long> {
    Page<GameEntity> findByNameContainingIgnoreCase(String namePart, Pageable pageable);
}
