package com.pixelarchive.webservice.converter;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.dto.GameDetailDTO;
import com.pixelarchive.webservice.entity.GameDetailEntity;
import com.pixelarchive.webservice.entity.GameEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class GameConverter {

    private final ObjectMapper mapper = new ObjectMapper();

    public List<GameDTO> convertFromRawg(String responseBody) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(responseBody);
            JsonNode results = root.get("results");

            List<GameDTO> games = new ArrayList<>();
            for (JsonNode gameNode : results) {
                GameDTO dto = new GameDTO();
                dto.setId(gameNode.get("id").asLong());
                dto.setName(gameNode.get("name").asText());
                dto.setRating(gameNode.get("rating").asDouble());
                dto.setBackgroundImage(gameNode.get("background_image").asText(""));

                if (gameNode.hasNonNull("released")) {
                    dto.setReleased(LocalDate.parse(gameNode.get("released").asText()));
                }

                games.add(dto);


            }

            return games;
        } catch (Exception e) {
            throw new RuntimeException("Eroare la parsarea raspunsului de la RAWG", e);
        }
    }

    public GameDTO convertFromEntity(GameEntity e) {
        GameDTO dto = new GameDTO();
        dto.setId(e.getId());
        dto.setName(e.getName());
        dto.setBackgroundImage(e.getBackgroundImage());
        dto.setRating(e.getRating());
        dto.setReleased(e.getReleased());
        return dto;
    }

    public GameEntity convertToEntity(GameDTO dto) {
        GameEntity e = new GameEntity();
        e.setId(dto.getId());
        e.setName(dto.getName());
        e.setBackgroundImage(dto.getBackgroundImage());
        e.setRating(dto.getRating());
        e.setReleased(dto.getReleased());
        return e;
    }
    public GameDetailDTO convertDetailEntityToDto(GameDetailEntity e) {
        GameDetailDTO dto = new GameDetailDTO();
        dto.setId(e.getId());
        dto.setName(e.getName());
        dto.setDescription(e.getDescription());
        dto.setMetacritic(e.getMetacritic());
        dto.setReleased(e.getReleased());
        dto.setRating(e.getRating());
        dto.setRatingTop(e.getRatingTop());
        dto.setBackgroundImage(e.getBackgroundImage());
        dto.setBackgroundImageAdditional(e.getBackgroundImageAdditional());
        // parse platforms JSON
        try {
            List<java.util.Map<String,Object>> plats = mapper.readValue(
                    e.getPlatformsJson(),
                    new TypeReference<List<Map<String,Object>>>(){}
            );
            dto.setPlatforms(plats);
        } catch (Exception ex) {
            dto.setPlatforms(List.of());
        }
        return dto;
    }

    public GameDetailEntity convertDetailDtoToEntity(GameDetailDTO dto) {
        GameDetailEntity e = new GameDetailEntity();
        e.setId(dto.getId());
        e.setName(dto.getName());
        e.setDescription(dto.getDescription());
        e.setMetacritic(dto.getMetacritic());
        e.setReleased(dto.getReleased());
        e.setRating(dto.getRating());
        e.setRatingTop(dto.getRatingTop());
        e.setBackgroundImage(dto.getBackgroundImage());
        e.setBackgroundImageAdditional(dto.getBackgroundImageAdditional());
        try {
            String json = mapper.writeValueAsString(dto.getPlatforms());
            e.setPlatformsJson(json);
        } catch (Exception ex) {
            throw new RuntimeException("Could not serialize platforms", ex);
        }
        return e;
    }

}
