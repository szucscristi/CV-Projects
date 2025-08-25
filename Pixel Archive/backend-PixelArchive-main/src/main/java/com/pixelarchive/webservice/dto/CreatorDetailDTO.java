package com.pixelarchive.webservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter @Setter
public class CreatorDetailDTO {
    private Long id;
    private String name;
    private String slug;
    private String image;

    @JsonProperty("image_background")
    private String imageBackground;

    private String description;

    @JsonProperty("games_count")
    private int gamesCount;

    @JsonProperty("reviews_count")
    private int reviewsCount;

    private String rating;

    @JsonProperty("rating_top")
    private int ratingTop;

    private LocalDateTime updated;
}
