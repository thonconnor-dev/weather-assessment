package com.assessment.weatherforecast.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.assessment.weatherforecast.external.OpenWeatherMapApi;
import com.assessment.weatherforecast.mapper.WeatherMapper;
import com.assessment.weatherforecast.model.CurrentWeatherResponse;
import com.assessment.weatherforecast.model.WeatherModel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {

    @Mock
    private OpenWeatherMapApi openWeatherMapApi;

    @Mock
    private WeatherMapper weatherMapper;

    @InjectMocks
    private WeatherService weatherService;

    @Test
    void getCurrentWeather_shouldInvokeApiAndMapper() {
        CurrentWeatherResponse apiResponse = new CurrentWeatherResponse();
        WeatherModel expected = WeatherModel.builder()
                .cityName("Austin")
                .zipCode("73301")
                .hitExternalApi(true)
                .build();

        when(openWeatherMapApi.getCurrentWeather("73301")).thenReturn(apiResponse);
        when(weatherMapper.map("73301", apiResponse)).thenReturn(expected);

        WeatherModel result = weatherService.getCurrentWeather("73301");

        assertThat(result).isSameAs(expected);
        verify(openWeatherMapApi).getCurrentWeather("73301");
        verify(weatherMapper).map("73301", apiResponse);
    }
}
