
package com.pixelarchive.webservice.service.impl;

import com.pixelarchive.webservice.dto.CreatorDTO;
import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.dto.PagedResult;
import com.pixelarchive.webservice.entity.Creator;
import com.pixelarchive.webservice.repository.CreatorRepository;
import com.pixelarchive.webservice.service.CreatorService;
import com.pixelarchive.webservice.service.impl.RawgService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class CreatorServiceImpl implements CreatorService {
    private final CreatorRepository repo;
    private final RawgService rawg;

    public CreatorServiceImpl(CreatorRepository repo, RawgService rawg) {
        this.repo = repo;
        this.rawg = rawg;
    }

    @Override
    public List<CreatorDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public CreatorDTO findById(Long id) {
        Creator c = repo.findById(id).orElseThrow();
        return toDto(c);
    }

    @Override
    public PagedResult<CreatorDTO> findAllPaged(int page, int size, String search) {
        var pageable = PageRequest.of(page - 1, size);
        Page<Creator> p = (search == null || search.isBlank())
                ? repo.findAll(pageable)
                : repo.findByNameContainingIgnoreCase(search, pageable);

        List<CreatorDTO> dtos = p.getContent().stream().map(this::toDto).collect(Collectors.toList());
        return new PagedResult<>(dtos, p.hasNext());
    }

    @Override
    public List<GameDTO> findGamesByCreator(Long creatorId, int page, int size, String ordering) {
        return rawg.fetchGamesByCreator(creatorId, page, size, ordering);
    }

    private CreatorDTO toDto(Creator c) {
        CreatorDTO dto = new CreatorDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setSlug(c.getSlug());
        dto.setImage(c.getImage());
        dto.setImageBackground(c.getImageBackground());
        dto.setGamesCount(c.getGamesCount());
        dto.setDescription(c.getDescription());
        return dto;
    }
}
