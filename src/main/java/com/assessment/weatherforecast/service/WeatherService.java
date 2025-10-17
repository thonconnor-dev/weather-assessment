package com.assessment.weatherforecast.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.assessment.weatherforecast.external.OpenWeatherMapApi;
import com.assessment.weatherforecast.mapper.WeatherMapper;
import com.assessment.weatherforecast.model.CurrentWeatherResponse;
import com.assessment.weatherforecast.model.WeatherModel;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Slf4j
public class WeatherService {
    private final OpenWeatherMapApi openWeatherMapApi;
    private final WeatherMapper weatherMapper;

    // weather info is cachable by zipcode
    @Cacheable(cacheNames = "weatherByZipCode", key = "#zipCode")
    public WeatherModel getCurrentWeather(String zipCode) {
        log.info("get current weather input zipcode={}", zipCode);
        // make http request to get info from external api
        CurrentWeatherResponse currentWeatherResponse =
                openWeatherMapApi.getCurrentWeather(zipCode);
        WeatherModel weatherModel = weatherMapper.map(zipCode, currentWeatherResponse);
        log.info("api call success {}", weatherModel);
        return weatherModel;
    }
}
