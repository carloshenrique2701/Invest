package com.invest.demo.services;

import com.invest.demo.client.BrasilApiClient;
import com.invest.demo.dto.external.BrasilApiHolidayResponse;
import com.invest.demo.entities.NationalHolidays;
import com.invest.demo.exceptions.InvalidParameterException;
import com.invest.demo.repositories.NationalHolidaysRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HolidayService {

    private final BrasilApiClient brasilApiClient;
    private final NationalHolidaysRepository nationalHolidaysRepository;

    public void syncHolidaysForYear (int year) {
        if (year < 1900 || year > 2100) throw new InvalidParameterException("Year not valid.");
        List<BrasilApiHolidayResponse> holidaysList = brasilApiClient.fetchHolidaysByYear(year);
        insertHolidays(holidaysList);
    }

    private void insertHolidays(List<BrasilApiHolidayResponse> holidaysList) {
        for (BrasilApiHolidayResponse holiday : holidaysList) {
            Optional<NationalHolidays> holidayVerification = nationalHolidaysRepository.findById(holiday.date());
            if (holidayVerification.isPresent()) {
                NationalHolidays existing = holidayVerification.get();
                String name = existing.getHolidayName();
                if (!name.contains(holiday.name())) {
                    existing.setHolidayName(name + " / " + holiday.name());
                    nationalHolidaysRepository.save(existing);
                }
            } else {
                nationalHolidaysRepository.save(new NationalHolidays(holiday.date(), holiday.name()));
            }
        }
    }

    @Transactional(readOnly = true)
    public boolean isBusinessDay(LocalDate date) {
        if (date == null) throw new InvalidParameterException("Invalid date for check.");
        if (DayOfWeek.SATURDAY.equals(date.getDayOfWeek()) || DayOfWeek.SUNDAY.equals(date.getDayOfWeek())) {
            return false;
        }
        return !nationalHolidaysRepository.existsById(date);
    }

}
