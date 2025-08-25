
package com.pixelarchive.webservice.repository;

import com.pixelarchive.webservice.entity.GameDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameDetailRepository extends JpaRepository<GameDetailEntity, Long> { }
