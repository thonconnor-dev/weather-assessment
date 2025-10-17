package com.assessment.weatherforecast.mapper;

import java.util.Optional;
import org.springframework.stereotype.Component;
import com.assessment.weatherforecast.model.CurrentWeatherResponse;
import com.assessment.weatherforecast.model.WeatherModel;
import com.assessment.weatherforecast.model.WeatherModel.Forecast;

@Component
public class WeatherMapper {
    public WeatherModel map(String zipCode, CurrentWeatherResponse weatherResponse) {
        return WeatherModel.builder().cityName(weatherResponse.getName()).zipCode(zipCode)
                .hitExternalApi(true)
                .current(Optional.ofNullable(weatherResponse.getMain())
                        .map(mainWeather -> Forecast.builder().temp(mainWeather.getTemp())
                                .feelLike(mainWeather.getFeelLike())
                                .minTemp(mainWeather.getMinTemp()).maxTemp(mainWeather.getMaxTemp())
                                .humidity(mainWeather.getHumidity())
                                .pressure(mainWeather.getPressure()).build())
                        .orElse(null))
                .build();
    }
}
