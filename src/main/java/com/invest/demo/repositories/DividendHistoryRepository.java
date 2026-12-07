package com.invest.demo.repositories;

import com.invest.demo.entities.DividendHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DividendHistoryRepository extends JpaRepository<DividendHistory, Long> {
}
