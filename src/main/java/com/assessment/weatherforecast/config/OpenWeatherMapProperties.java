package com.assessment.weatherforecast.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import lombok.Data;

@Component
@ConfigurationProperties(prefix = "external.openweathermap")
@Data
public class OpenWeatherMapProperties {
    private String apiKey;
    private ForecastApiProperties forecast;

    @Data
    public static class ForecastApiProperties {
        private String url;
    }
}
