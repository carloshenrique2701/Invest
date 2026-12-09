package com.invest.demo.repositories;

import com.invest.demo.entities.ConsolidatedMetrics;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConsolidatedMetricsRepository extends JpaRepository<ConsolidatedMetrics, Long> {
    Optional<ConsolidatedMetrics> findByAsset_TickerCode(String assetTickerCode);
}
