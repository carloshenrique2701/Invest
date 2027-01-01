package com.invest.demo.client;

import com.invest.demo.dto.external.BcbSeriesResponse;
import com.invest.demo.exceptions.ExternalApiException;
import com.invest.demo.exceptions.InvalidParameterException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
@RequiredArgsConstructor
public class BcbClient {

    private final RestClient restClient;
    private static final String BCB_URL = "https://api.bcb.gov.br/dados/serie/bcdata.sgs.{seriesCode}/dados?formato=json&dataInicial={startDate}&dataFinal={endDate}";
    private static final DateTimeFormatter BCB_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public List<BcbSeriesResponse> fetchSeries(int seriesCode, LocalDate startDate, LocalDate endDate) {

        if (startDate == null || endDate == null) throw new InvalidParameterException("Period can't be null.");

        String formatedStartDate = startDate.format(BCB_DATE_FORMATTER);
        String formatedEndDate = endDate.format(BCB_DATE_FORMATTER);

        try {
            BcbSeriesResponse[] response = restClient.get()
                    .uri(BCB_URL, seriesCode, formatedStartDate, formatedEndDate)
                    .retrieve()
                    .body(BcbSeriesResponse[].class);

            return response == null ? List.of() : List.of(response);

        } catch (RestClientException e) {
            throw new ExternalApiException("Failed to fetch this series code: " + seriesCode + " and this period of time: " + formatedStartDate + " ~~~ " + formatedEndDate);
        }
    }

}
