package com.invest.demo.controllers;


import com.invest.demo.dto.DailyQuoteResponse;
import com.invest.demo.dto.DividendResponse;
import com.invest.demo.services.MarketDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/assets/{ticker}")
@RequiredArgsConstructor
public class MarketDataController {

    private final MarketDataService marketDataService;

    @GetMapping("/quotes")
    public ResponseEntity<List<DailyQuoteResponse>> getQuotesHistory (
            //LocalDate format: YYYY-MM-DD
            @PathVariable String ticker, @RequestParam LocalDate startDate, @RequestParam LocalDate endDate
            ) {
        return ResponseEntity.ok().body(
                marketDataService.getQuotesHistory(ticker, startDate, endDate)
        );
    }

    @GetMapping("/dividends")
    public ResponseEntity<List<DividendResponse>> getDividendHistory  (
            @PathVariable String ticker
    ) {
        return ResponseEntity.ok().body(
                marketDataService.getDividendHistory(ticker)
        );
    }

}
