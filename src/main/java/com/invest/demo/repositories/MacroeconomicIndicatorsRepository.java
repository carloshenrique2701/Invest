package com.invest.demo.repositories;

import com.invest.demo.entities.MacroeconomicIndicators;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface MacroeconomicIndicatorsRepository extends JpaRepository<MacroeconomicIndicators, LocalDate> {
}
