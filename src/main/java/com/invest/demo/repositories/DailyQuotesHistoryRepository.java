package com.invest.demo.repositories;

import com.invest.demo.entities.DailyQuotesHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface DailyQuotesHistoryRepository extends JpaRepository<DailyQuotesHistory, Long> {
    List<DailyQuotesHistory> findByAsset_TickerCodeAndTradingDateBetweenOrderByTradingDateAsc(String assetTickerCode, LocalDate tradingDateAfter, LocalDate tradingDateBefore);
}
