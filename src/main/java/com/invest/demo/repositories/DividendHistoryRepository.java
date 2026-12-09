package com.invest.demo.repositories;

import com.invest.demo.entities.DividendHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DividendHistoryRepository extends JpaRepository<DividendHistory, Long> {
    List<DividendHistory> findByAsset_TickerCodeOrderByExDividendDateDesc(String assetTickerCode);
}
