package com.invest.demo.services;

import com.invest.demo.dto.ConsolidatedMetricsResponse;
import com.invest.demo.entities.ConsolidatedMetrics;
import com.invest.demo.exceptions.InvalidParameterException;
import com.invest.demo.exceptions.ResourceNotFoundException;
import com.invest.demo.repositories.AssetRepository;
import com.invest.demo.repositories.ConsolidatedMetricsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MetricsService {

    private final ConsolidatedMetricsRepository consolidatedMetricsRepository;
    private final AssetRepository assetRepository;

    @Transactional(readOnly = true)
    public ConsolidatedMetricsResponse getConsolidatedMetrics(String tickerCode) {

        String finalTickerCode = validateAndNormalizeTicker(tickerCode);

        ConsolidatedMetrics metrics = consolidatedMetricsRepository.findByAsset_TickerCode(finalTickerCode)
                .orElseThrow(() -> new ResourceNotFoundException("Consolidated metrics not found for ticker: " + tickerCode));

        return ConsolidatedMetricsResponse.fromEntity(metrics);

    }

    private String validateAndNormalizeTicker(String tickerCode) {
        if (tickerCode == null || tickerCode.isBlank()) throw new InvalidParameterException("Invalid Ticker Code: " + tickerCode);
        String finalTickerCode = tickerCode.trim().toUpperCase();
        if (!assetRepository.existsByTickerCode(finalTickerCode)) throw new ResourceNotFoundException("Asset not found by Ticker Code: " + finalTickerCode);
        return finalTickerCode;
    }

}
