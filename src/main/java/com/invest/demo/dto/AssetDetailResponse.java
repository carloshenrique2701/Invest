package com.invest.demo.dto;

import com.invest.demo.entities.Asset;

import java.time.Instant;
import java.time.LocalDate;

//Show compete infos of the selected asset
public record AssetDetailResponse(
        String tickerCode,
        String assetName,
        String category,
        LocalDate maturityDate,
        Instant lastUpdate
) {

    public static AssetDetailResponse fromEntity(Asset entity) {

        return entity == null ? null : new AssetDetailResponse(
                entity.getTickerCode(),
                entity.getName(),
                entity.getCategory(),
                entity.getMaturityDate(),
                entity.getLastUpdate()
        );
    }
}
