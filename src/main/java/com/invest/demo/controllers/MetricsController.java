package com.invest.demo.controllers;

import com.invest.demo.dto.ConsolidatedMetricsResponse;
import com.invest.demo.services.MetricsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/assets/{ticker}/metrics")
public class MetricsController {

    private final MetricsService metricsService;

    @GetMapping
    public ResponseEntity<ConsolidatedMetricsResponse> getConsolidatedMetrics (
            @PathVariable String ticker
    ) {
        return ResponseEntity.ok().body(
                metricsService.getConsolidatedMetrics(ticker)
        );
    }


}
