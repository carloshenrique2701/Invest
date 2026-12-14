package com.invest.demo.dto;

import com.invest.demo.entities.DividendHistory;

import java.math.BigDecimal;
import java.time.LocalDate;

//List the payment history of the asset
public record DividendResponse(
        LocalDate exDividendDate,
        BigDecimal amountPerShare,
        String distributionType
) {

    public static DividendResponse fromEntity(DividendHistory entity) {
        return entity == null ? null : new DividendResponse(
                entity.getExDividendDate(),
                entity.getAmountPerShare(),
                entity.getDistributionType()
        );
    }

}
