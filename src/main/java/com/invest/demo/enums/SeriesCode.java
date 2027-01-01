package com.invest.demo.enums;

public enum SeriesCode {
    SELIC(11),
    CDI(12),
    IPCA(433);

    private final int seriesCode;

    SeriesCode(int seriesCode) {
        this.seriesCode = seriesCode;
    }

    public int getSeriesCode() {
        return seriesCode;
    }
}
