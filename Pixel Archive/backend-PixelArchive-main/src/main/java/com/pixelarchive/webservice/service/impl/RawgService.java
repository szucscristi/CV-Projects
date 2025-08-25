package com.pixelarchive.webservice.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.pixelarchive.webservice.converter.GameConverter;
import com.pixelarchive.webservice.dto.CreatorDetailDTO;
import com.pixelarchive.webservice.dto.CreatorPageDTO;
import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.dto.GameDetailDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class RawgService {
    private final RestTemplate rest;
    private final GameConverter conv;
    @Value("${rawg.api.key}") String apiKey;
    @Value("${rawg.api.base-url}") String baseUrl;

    public RawgService(RestTemplate rest, GameConverter conv) { this.rest = rest; this.conv = conv; }

    public List<GameDTO> fetchGames(int page, int size, String ordering) {
        var url = String.format("%s/games?key=%s&page=%d&page_size=%d&ordering=%s",
                baseUrl, apiKey, page, size, ordering);
        var resp = rest.getForEntity(url, String.class);
        if (!resp.getStatusCode().is2xxSuccessful())
            throw new RuntimeException("RAWG error");
        return conv.convertFromRawg(resp.getBody());
    }

    public GameDetailDTO fetchGameDetails(Long id) {
        String url = String.format("%s/games/%d?key=%s", baseUrl, id, apiKey);
        return rest.getForObject(url, GameDetailDTO.class);
    }

    public CreatorPageDTO fetchCreators(int page, int pageSize) {
        String url = String.format("%s/creators?key=%s&page=%d&page_size=%d",
                baseUrl, apiKey, page, pageSize);
        return rest.getForObject(url, CreatorPageDTO.class);
    }

    public CreatorDetailDTO fetchCreatorDetails(Long id) {
        String url = String.format("%s/creators/%d?key=%s",
                baseUrl, id, apiKey);
        return rest.getForObject(url, CreatorDetailDTO.class);
    }

    public List<GameDTO> fetchGamesByCreator(Long creatorId, int page, int size, String ordering) {
        String url = String.format(
                "%s/games?key=%s&creators=%d&page=%d&page_size=%d&ordering=%s",
                baseUrl, apiKey, creatorId, page, size, ordering == null ? "" : ordering
        );
        ResponseEntity<String> resp = rest.getForEntity(url, String.class);
        if (!resp.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("RAWG error fetching games by creator");
        }
        return conv.convertFromRawg(resp.getBody());
    }
}
