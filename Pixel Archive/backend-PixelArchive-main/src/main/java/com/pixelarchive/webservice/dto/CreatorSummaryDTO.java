
package com.pixelarchive.webservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CreatorSummaryDTO {
    private Long id;
    private String name;
    private String slug;
    private String image;
    private String image_background;
    private int games_count;
}