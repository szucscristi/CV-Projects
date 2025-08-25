
package com.pixelarchive.webservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class GameDetailDTO {
    private Long id;
    private String slug;
    private String name;
    private String nameOriginal;
    private String description;
    private Integer metacritic;
    private LocalDate released;
    private Boolean tba;
    private LocalDateTime updated;
    private String backgroundImage;
    private String backgroundImageAdditional;
    private String website;
    private Double rating;
    private Integer ratingTop;
    private Integer added;
    private Integer playtime;
    private Integer screenshotsCount;
    private Integer moviesCount;
    private Integer creatorsCount;
    private Integer achievementsCount;
    private String redditUrl;
    private String redditName;
    private String redditDescription;
    private String redditLogo;
    private Integer redditCount;
    private String twitchCount;
    private String youtubeCount;
    private Integer reviewsTextCount;
    private Integer ratingsCount;
    private Integer suggestionsCount;
    private List<String> alternativeNames;
    private String metacriticUrl;
    private Integer parentsCount;
    private Integer additionsCount;
    private Integer gameSeriesCount;
    private Map<String, Object> esrbRating;
    private List<Map<String,Object>> platforms;
}
