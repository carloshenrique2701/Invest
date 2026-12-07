package com.invest.demo.repositories;

import com.invest.demo.entities.DailyQuotesHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DailyQuotesHistoryRepository extends JpaRepository<DailyQuotesHistory, Long> {
}
