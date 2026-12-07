package com.invest.demo.repositories;

import com.invest.demo.entities.ConsolidatedMetrics;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsolidatedMetricsRepository extends JpaRepository<ConsolidatedMetrics, Long> {
}
