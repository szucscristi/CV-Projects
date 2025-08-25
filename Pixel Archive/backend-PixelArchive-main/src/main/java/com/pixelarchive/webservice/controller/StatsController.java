// src/main/java/com/pixelarchive/webservice/controller/StatsController.java
package com.pixelarchive.webservice.controller;

import com.pixelarchive.webservice.dto.GameCountStat;
import com.pixelarchive.webservice.service.StatsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stats")
@CrossOrigin(origins = "*")
public class StatsController {

    private final StatsService stats;

    public StatsController(StatsService stats) {
        this.stats = stats;
    }

    /** Top games added to wishlist this month */
    @GetMapping("/wishlist-by-game")
    public List<GameCountStat> wishlistByGame(
            @RequestParam(required = false, defaultValue = "0") int year,
            @RequestParam(required = false, defaultValue = "0") int month
    ) {
        return stats.getWishlistByGameStats(year, month);
    }

    /** Top games completed this month */
    @GetMapping("/completed-by-game")
    public List<GameCountStat> completedByGame(
            @RequestParam(required = false, defaultValue = "0") int year,
            @RequestParam(required = false, defaultValue = "0") int month
    ) {
        return stats.getCompletionByGameStats(year, month);
    }
}
