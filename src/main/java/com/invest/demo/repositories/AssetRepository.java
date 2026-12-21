package com.invest.demo.repositories;

import com.invest.demo.entities.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    Optional<Asset> findByTickerCode(String tickerCode);
    List<Asset> findByCategory(String category);
    boolean existsByTickerCode(String tickerCode);
}
