package com.assessment.weatherforecast.exception;

public class WeatherCustomException extends RuntimeException {
    public WeatherCustomException(String errorMsg) {
        super(errorMsg);
    }
}
