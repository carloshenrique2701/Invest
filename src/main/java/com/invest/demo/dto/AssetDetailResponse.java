package com.invest.demo.dto;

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
}
