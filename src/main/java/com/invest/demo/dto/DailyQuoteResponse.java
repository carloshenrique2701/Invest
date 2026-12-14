package com.invest.demo.dto;

import com.invest.demo.entities.DailyQuotesHistory;

import java.math.BigDecimal;
import java.time.LocalDate;

//Return only the math points of each trading day, without repeating the parent asset's data at each point on the chart
public record DailyQuoteResponse(
        LocalDate tradingDate,
        BigDecimal closePrice,
        BigDecimal adjustedPrice,
        BigDecimal dailyTradedAnnualYield,
        BigDecimal logReturn,
        BigDecimal dailyDrawdown,
        BigDecimal rollingVolatility21d
) {

    public static DailyQuoteResponse fromEntity(DailyQuotesHistory entity) {
        return entity == null ? null : new DailyQuoteResponse(
                entity.getTradingDate(),
                entity.getClosePrice(),
                entity.getAdjustedPrice(),
                entity.getDailyTradedAnnual(),
                entity.getLogReturn(),
                entity.getDailyDrawdown(),
                entity.getRollingVolatility()
        );
    }

}
