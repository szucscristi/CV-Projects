
package com.pixelarchive.webservice.service.impl;

import com.pixelarchive.webservice.dto.GameCountStat;
import com.pixelarchive.webservice.model.GameStatus;
import com.pixelarchive.webservice.repository.StatsRepository;
import com.pixelarchive.webservice.service.StatsService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StatsServiceImpl implements StatsService {

    private final StatsRepository statsRepo;

    public StatsServiceImpl(StatsRepository statsRepo) {
        this.statsRepo = statsRepo;
    }

    private int currentYear()  { return LocalDate.now().getYear(); }
    private int currentMonth() { return LocalDate.now().getMonthValue(); }

    @Override
    public List<GameCountStat> getWishlistByGameStats(int year, int month) {
        return statsRepo.countByGameAndStatusInMonth(
                GameStatus.WISHLIST,
                year>0?year:currentYear(),
                month>0?month:currentMonth()
        );
    }

    @Override
    public List<GameCountStat> getCompletionByGameStats(int year, int month) {
        return statsRepo.countByGameAndStatusInMonth(
                GameStatus.COMPLETED,
                year>0?year:currentYear(),
                month>0?month:currentMonth()
        );
    }
}
