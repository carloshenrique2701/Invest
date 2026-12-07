package com.invest.demo.entities;

import jakarta.persistence.*;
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
@Table(name = "daily_quotes_history")
public class DailyQuotesHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "trading_date")
    private LocalDate tradingDate;

    @Column(name = "close_price")
    private BigDecimal closePrice;

    @Column(name = "adjusted_price")
    private BigDecimal adjustedPrice;

    @Column(name = "daily_traded_annual_yield")
    private BigDecimal dailyTradedAnnual;

    @Column(name = "log_return")
    private BigDecimal logReturn;

    @Column(name = "daily_drawdown")
    private BigDecimal dailyDrawdown;

    @Column(name = "rolling_volatility_21d")
    private BigDecimal rollingVolatility;

    @ManyToOne
    @JoinColumn(name = "asset_id")
    private Asset asset;

}
