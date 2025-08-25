
package com.pixelarchive.webservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CreatorDTO {
    private Long id;
    private String name;
    private String slug;
    private String image;
    private String imageBackground;
    private Integer gamesCount;
    private String description;
}
