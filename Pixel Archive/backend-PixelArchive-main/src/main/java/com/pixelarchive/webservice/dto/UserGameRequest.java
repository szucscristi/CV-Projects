
package com.pixelarchive.webservice.dto;

public class UserGameRequest {
    private Long gameId;
    private String status;  // "WISHLIST" sau "COMPLETED"

    public Long getGameId() { return gameId; }
    public void setGameId(Long gameId) { this.gameId = gameId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
