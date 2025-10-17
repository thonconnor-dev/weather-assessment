package com.assessment.weatherforecast.external;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.assessment.weatherforecast.config.OpenWeatherMapProperties;
import com.assessment.weatherforecast.exception.WeatherCustomException;
import com.assessment.weatherforecast.model.CurrentWeatherResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@AllArgsConstructor
@Slf4j
public class OpenWeatherMapApi {
    private final RestTemplate restTemplate;
    private OpenWeatherMapProperties properties;

    /**
     * get current weather info from open weather map api https://openweathermap.org/current#zip
     * 
     * @param zipCode
     * @return response from api
     */
    public CurrentWeatherResponse getCurrentWeather(String zipCode) {
        try {
            log.info("request weather info from external api");
            ResponseEntity<CurrentWeatherResponse> response = restTemplate.getForEntity(
                    UriComponentsBuilder.fromUriString(properties.getForecast().getUrl())
                            .queryParam("zip", zipCode + ",us") // default us region
                            .queryParam("appid", properties.getApiKey())
                            .queryParam("units", "imperial").build().toUri(),
                    CurrentWeatherResponse.class);
            return response.getBody();
        } catch (RestClientException ex) {
            log.error("error during call weather api", ex);
            throw new WeatherCustomException(ex.toString());
        }
    }
}
