package com.invest.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "asset")
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "asset_name")
    private String name;

    @Column(name = "category")
    private String category;

    @Column(name = "maturity_date")
    private LocalDate maturityDate;

    @Column(name = "last_update")
    private Instant lastUpdate;

    @Column(name = "ticker_code")
    private String tickerCode;

}
