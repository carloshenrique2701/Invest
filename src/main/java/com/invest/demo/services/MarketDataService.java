package com.invest.demo.services;

import com.invest.demo.dto.DailyQuoteResponse;
import com.invest.demo.dto.DividendResponse;
import com.invest.demo.entities.DailyQuotesHistory;
import com.invest.demo.entities.DividendHistory;
import com.invest.demo.exceptions.InvalidParameterException;
import com.invest.demo.exceptions.ResourceNotFoundException;
import com.invest.demo.repositories.AssetRepository;
import com.invest.demo.repositories.DailyQuotesHistoryRepository;
import com.invest.demo.repositories.DividendHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MarketDataService {

    private final DailyQuotesHistoryRepository dailyQuotesHistoryRepository;
    private final DividendHistoryRepository dividendHistoryRepository;
    private final AssetRepository assetRepository;

    @Transactional(readOnly = true)
    public List<DailyQuoteResponse> getQuotesHistory(String tickerCode, LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) throw new InvalidParameterException("Invalid Parameters.");
        if (startDate.isAfter(endDate)) throw new InvalidParameterException("Start Date can't be after End Date.");

        String finalTickerCode = validateAndNormalizeTicker(tickerCode);

        List<DailyQuotesHistory> list = dailyQuotesHistoryRepository.findByAsset_TickerCodeAndTradingDateBetweenOrderByTradingDateAsc(finalTickerCode, startDate, endDate);

        return list.stream().map(DailyQuoteResponse::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public List<DividendResponse> getDividendHistory (String tickerCode) {

        String finalTickerCode = validateAndNormalizeTicker(tickerCode);

        List<DividendHistory> list = dividendHistoryRepository.findByAsset_TickerCodeOrderByExDividendDateDesc(finalTickerCode);
        return list.stream().map(DividendResponse::fromEntity).toList();
    }

    private String validateAndNormalizeTicker(String tickerCode) {
        if (tickerCode == null || tickerCode.isBlank()) throw new InvalidParameterException("Invalid Ticker Code: " + tickerCode);
        String finalTickerCode = tickerCode.trim().toUpperCase();
        if (!assetRepository.existsByTickerCode(finalTickerCode)) throw new ResourceNotFoundException("Asset not found by Ticker Code: " + finalTickerCode);

        return finalTickerCode;
    }

}
