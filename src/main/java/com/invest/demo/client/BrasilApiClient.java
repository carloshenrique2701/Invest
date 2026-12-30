package com.invest.demo.client;

import com.invest.demo.dto.external.BrasilApiHolidayResponse;
import com.invest.demo.exceptions.ExternalApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BrasilApiClient {

    private final RestClient restClient;
    private static final String HOLIDAYS_URL = "https://brasilapi.com.br/api/feriados/v1/{year}";

    public List<BrasilApiHolidayResponse> fetchHolidaysByYear(int year) {
        try {

            BrasilApiHolidayResponse[] response = restClient.get()
                    .uri(HOLIDAYS_URL, year)
                    .retrieve()
                    .body(BrasilApiHolidayResponse[].class);

            return response == null ? List.of() : List.of(response);

        } catch (RestClientException e) {
            throw new ExternalApiException("Failed to fetch holidays from BrasilAPI for year: " + year);
        }
    }
}
