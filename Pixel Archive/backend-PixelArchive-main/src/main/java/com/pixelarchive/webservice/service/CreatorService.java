
package com.pixelarchive.webservice.service;

import com.pixelarchive.webservice.dto.CreatorDTO;
import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.dto.PagedResult;

import java.util.List;

public interface CreatorService {

    List<CreatorDTO> findAll();
    CreatorDTO findById(Long id);

    PagedResult<CreatorDTO> findAllPaged(int page, int size, String search);

    List<GameDTO> findGamesByCreator(Long creatorId, int page, int size, String ordering);
}
