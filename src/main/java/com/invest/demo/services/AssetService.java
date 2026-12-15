package com.invest.demo.services;

import com.invest.demo.dto.AssetDetailResponse;
import com.invest.demo.dto.AssetSummaryResponse;
import com.invest.demo.entities.Asset;
import com.invest.demo.exceptions.InvalidParameterException;
import com.invest.demo.exceptions.ResourceNotFoundException;
import com.invest.demo.repositories.AssetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetService {

    private final AssetRepository assetRepository;

    @Transactional(readOnly = true)
    public List<AssetSummaryResponse> findAll() {
        List<Asset> list = assetRepository.findAll();
        return list.stream()
                .map(AssetSummaryResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AssetSummaryResponse> findByCategory(String category) {
        if (category == null || category.isBlank()) throw new InvalidParameterException("This category is not valid.");

        List<Asset> list = assetRepository.findByCategory(category.trim().toUpperCase());
        return list.stream()
                .map(AssetSummaryResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public AssetDetailResponse findByTicker(String tickerCode) {
        if (tickerCode == null || tickerCode.isBlank()) throw new InvalidParameterException("This ticker code is not valid.");

        Asset a = assetRepository.findByTickerCode(tickerCode.toUpperCase().trim())
                .orElseThrow(() -> new ResourceNotFoundException("Ticker code not found: " + tickerCode));

        return AssetDetailResponse.fromEntity(a);
    }

}
