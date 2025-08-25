
package com.pixelarchive.webservice.service;

import com.pixelarchive.webservice.dto.GameCountStat;
import java.util.List;

public interface StatsService {
    List<GameCountStat> getWishlistByGameStats(int year, int month);
    List<GameCountStat> getCompletionByGameStats(int year, int month);
}
