package com.invest.demo.dto;

import com.invest.demo.entities.Asset;

import java.time.LocalDate;

//Assets list without unnecessary heavy data.
public record AssetSummaryResponse(
        String tickerCode,
        String assetName,
        String category,
        LocalDate maturityDate
) {

    public static AssetSummaryResponse fromEntity(Asset entity) {

        return entity == null? null : new AssetSummaryResponse(
                entity.getTickerCode(),
                entity.getName(),
                entity.getCategory(),
                entity.getMaturityDate()
        );

    }

}
