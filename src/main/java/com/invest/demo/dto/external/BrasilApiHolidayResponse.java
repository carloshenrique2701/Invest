package com.invest.demo.dto.external;

import java.time.LocalDate;

public record BrasilApiHolidayResponse(
        LocalDate date,
        String name,
        String type
) {
}
