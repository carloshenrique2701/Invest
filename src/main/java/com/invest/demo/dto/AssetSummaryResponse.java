package com.invest.demo.dto;

import java.time.LocalDate;

//Assets list without unnecessary heavy data.
public record AssetSummaryResponse(
        String tickerCode,
        String assetName,
        String category,
        LocalDate maturityDate
) {
}
