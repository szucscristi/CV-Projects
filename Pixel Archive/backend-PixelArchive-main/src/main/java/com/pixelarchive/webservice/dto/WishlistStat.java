
package com.pixelarchive.webservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WishlistStat {
    private final String gameName;
    private final Long   count;

    public WishlistStat(String gameName, Long count) {
        this.gameName = gameName;
        this.count    = count;
    }
}
