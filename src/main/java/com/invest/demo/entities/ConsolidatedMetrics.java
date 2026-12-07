package com.invest.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "consolidated_metrics")
public class ConsolidatedMetrics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "annual_volatility")
    private BigDecimal annualVolatility;

    @Column(name = "max_drawdown")
    private BigDecimal maxDrawdown;

    @Column(name = "sharpe_index")
    private BigDecimal sharpeIndex;

    @Column(name = "beta")
    private BigDecimal beta;

    @Column(name = "ibov_correlation")
    private BigDecimal ibovCorrelation;

    @Column(name = "win_rate")
    private BigDecimal winRate;

    @Column(name = "dividend_yield_12m")
    private BigDecimal dividendYield;

    @Column(name = "update_dt")
    private Instant updateDate;

    @OneToOne
    @JoinColumn(name = "asset_id")
    private Asset asset;

}
