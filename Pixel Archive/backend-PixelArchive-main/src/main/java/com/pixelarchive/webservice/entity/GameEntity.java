package com.pixelarchive.webservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "game")
@Getter
@Setter
public class GameEntity {

    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "background_image")
    private String backgroundImage;

    private Double rating;

    private LocalDate released;

    @CreationTimestamp
    @Column(
            name = "created_at",
            nullable = false,
            updatable = false,
            columnDefinition = "DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6)"
    )
    private LocalDateTime createdAt;

}
