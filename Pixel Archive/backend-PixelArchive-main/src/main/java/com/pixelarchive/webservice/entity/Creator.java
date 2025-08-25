package com.pixelarchive.webservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "creator")
@Getter
@Setter
public class Creator {
    @Id
    private Long id;

    private String name;
    private String slug;
    private String image;

    @Column(name = "image_background")
    private String imageBackground;

    @Column(name = "games_count")
    private Integer gamesCount;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String description;

    @Column(name = "reviews_count")
    private Integer reviewsCount;

    private String rating;

    @Column(name = "rating_top")
    private Integer ratingTop;

    private LocalDateTime updated;
}
