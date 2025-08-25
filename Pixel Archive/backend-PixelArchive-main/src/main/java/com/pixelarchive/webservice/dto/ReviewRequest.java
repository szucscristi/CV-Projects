
package com.pixelarchive.webservice.dto;

import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;

@Getter
@Setter
public class ReviewRequest {
    @NotBlank(message = "Content must not be blank")
    private String content;
}
