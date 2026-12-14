package com.invest.demo.dto;


import com.invest.demo.entities.ConsolidatedMetrics;

import java.math.BigDecimal;
import java.time.Instant;

//Show consolidate indicators of the asset
public record ConsolidatedMetricsResponse(
        String tickerCode,
        BigDecimal annualVolatility,
        BigDecimal maxDrawdown,
        BigDecimal sharpeIndex,
        BigDecimal beta,
        BigDecimal ibovCorrelation,
        BigDecimal winRate,
        BigDecimal dividendYield12m,
        Instant updateDate
) {

    public static ConsolidatedMetricsResponse fromEntity(ConsolidatedMetrics entity) {

        if (entity == null || entity.getAsset() == null) return null;

        return new ConsolidatedMetricsResponse(
                entity.getAsset().getTickerCode(),
                entity.getAnnualVolatility(),
                entity.getMaxDrawdown(),
                entity.getSharpeIndex(),
                entity.getBeta(),
                entity.getIbovCorrelation(),
                entity.getWinRate(),
                entity.getDividendYield(),
                entity.getUpdateDate()
        );

    }

}
