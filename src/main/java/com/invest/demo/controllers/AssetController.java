package com.invest.demo.controllers;

import com.invest.demo.dto.AssetDetailResponse;
import com.invest.demo.dto.AssetSummaryResponse;
import com.invest.demo.services.AssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
@RequiredArgsConstructor
public class AssetController {

    private final AssetService assetService;

    @GetMapping
    public ResponseEntity<List<AssetSummaryResponse>> getAssets(
            @RequestParam(required = false) String category) {
        return ResponseEntity.ok().body(
                (category != null && !category.isBlank()) ?
                assetService.findByCategory(category) :
                assetService.findAll()
        );
    }

    @GetMapping("/{ticker}")
    public ResponseEntity<AssetDetailResponse> getAssetByTickerCode(
            @PathVariable String ticker
    ) {
        return ResponseEntity.ok().body(
                assetService.findByTicker(ticker)
        );
    }

}