package com.assessment.weatherforecast.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CurrentWeatherResponse {
    private String name;
    private MainWeather main;

    @Data
    public static class MainWeather {
        private String temp;
        @JsonProperty("feels_like")
        private String feelLike;
        @JsonProperty("temp_min")
        private String minTemp;
        @JsonProperty("temp_max")
        private String maxTemp;
        private String pressure;
        private String humidity;
    }
}
