
package com.pixelarchive.webservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "game_detail")
@Getter
@Setter
public class GameDetailEntity {

    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer metacritic;
    private LocalDate released;

    private Double rating;

    @Column(name = "rating_top")
    private Integer ratingTop;

    @Column(name = "background_image", columnDefinition = "TEXT")
    private String backgroundImage;

    @Column(name = "background_image_additional", columnDefinition = "TEXT")
    private String backgroundImageAdditional;

    @Column(name = "platforms_json", columnDefinition = "TEXT")
    private String platformsJson;

}
