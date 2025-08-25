
package com.pixelarchive.webservice.dto;

public class GameCountStat {
    private String gameName;
    private Long count;

    public GameCountStat(String gameName, Long count) {
        this.gameName = gameName;
        this.count    = count;
    }
    public String getGameName() { return gameName; }
    public Long   getCount()    { return count;    }
}
