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
@Table(name = "dividend_history")
public class DividendHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ex_dividend_date")
    private LocalDate exDividendDate; //Deadline for the accountant to have to receive the value of each Asset

    @Column(name = "amount_per_share")
    private BigDecimal amountPerShare;

    @Column(name = "distribution_type")
    private String distributionType;

    @ManyToOne
    @JoinColumn(name = "asset_id")
    private Asset asset;

}
