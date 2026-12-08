package com.invest.demo.dto;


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
}
