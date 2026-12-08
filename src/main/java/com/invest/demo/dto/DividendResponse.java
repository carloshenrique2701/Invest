package com.invest.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

//List the payment history of the asset
public record DividendResponse(
        LocalDate exDividendDate,
        BigDecimal amountPerShare,
        String distributionType
) {
}
