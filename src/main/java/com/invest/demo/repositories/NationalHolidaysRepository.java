package com.invest.demo.repositories;

import com.invest.demo.entities.NationalHolidays;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface NationalHolidaysRepository extends JpaRepository<NationalHolidays, LocalDate> {
}
