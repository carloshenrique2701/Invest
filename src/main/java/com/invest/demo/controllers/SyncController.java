package com.invest.demo.controllers;

import com.invest.demo.services.HolidayService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/admin/sync")
@RequiredArgsConstructor
public class SyncController {

    private final HolidayService holidayService;

    @PostMapping("/holidays/{year}")
    public ResponseEntity<String> syncHolidaysForYear (
            @PathVariable int year
    ) {
        holidayService.syncHolidaysForYear(year);
        return ResponseEntity.ok("Holidays synced successfully for year: " + year);
    }

    @GetMapping("/holidays/is-business-day")
    public ResponseEntity<Boolean> isBusinessDay (
            @RequestParam LocalDate date
    ) {
        return ResponseEntity.ok().body(holidayService.isBusinessDay(date));
    }


}
