
package com.pixelarchive.webservice.repository;

import com.pixelarchive.webservice.entity.Creator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreatorRepository extends JpaRepository<Creator, Long> {
    Page<Creator> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
