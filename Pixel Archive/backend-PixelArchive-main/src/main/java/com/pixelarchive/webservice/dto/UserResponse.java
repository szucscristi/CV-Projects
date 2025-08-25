
package com.pixelarchive.webservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {
    private Long id;
    private String username;
    private String displayName;
    private boolean locked;
}
