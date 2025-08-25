
package com.pixelarchive.webservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class ReviewDTO {
    private Long id;
    private String username;
    private Long gameId;
    private String content;
    private Instant createdAt;
    private String displayName;
}
