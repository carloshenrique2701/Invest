package com.invest.demo.dto.external;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record BcbSeriesResponse(
        @JsonProperty("data") String date,
        @JsonProperty("valor")BigDecimal value
        ) {
}
