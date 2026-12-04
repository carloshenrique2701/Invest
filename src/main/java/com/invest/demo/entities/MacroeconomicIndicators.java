package com.invest.demo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "macroeconomic_indicators")
public class MacroeconomicIndicators {

    @Id
    @Column(name = "reference_date")
    private LocalDate referenceDate;

    @Column(name = "daily_selic_rate")
    private BigDecimal dailySelicRate;

    @Column(name = "daily_selic_factor")
    private BigDecimal dailySelicFactor;

    @Column(name = "daily_cdi_rate")
    private BigDecimal dailyCDIRate;

    @Column(name = "daily_cdi_factor")
    private BigDecimal dailyCDIFactor;

    @Column(name = "monthly_ipca")
    private BigDecimal monthlyIPCA;

}
