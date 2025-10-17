package com.assessment.weatherforecast.controller;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import com.assessment.weatherforecast.model.WeatherModel;
import com.assessment.weatherforecast.service.WeatherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@ExtendWith(MockitoExtension.class)
class WeatherControllerTest {

    @Mock
    private WeatherService weatherService;

    @InjectMocks
    private WeatherController weatherController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
        viewResolver.setPrefix("/templates/");
        viewResolver.setSuffix(".html");

        mockMvc = MockMvcBuilders
                .standaloneSetup(weatherController)
                .setViewResolvers(viewResolver)
                .build();
    }

    @Test
    void whenZipCodeMissing_thenValidationError() throws Exception {
        mockMvc.perform(get("/weather/current").param("zipCode", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("weather"))
                .andExpect(model().attribute("zipCodeError", "Zip code is required."));

        verifyNoInteractions(weatherService);
    }

    @Test
    void whenZipCodeNotNumeric_thenValidationError() throws Exception {
        mockMvc.perform(get("/weather/current").param("zipCode", "123AB"))
                .andExpect(status().isOk())
                .andExpect(view().name("weather"))
                .andExpect(model().attribute("zipCodeError", "Zip code must contain digits only."));

        verifyNoInteractions(weatherService);
    }

    @Test
    void whenZipCodeValid_thenDelegatesToService() throws Exception {
        WeatherModel.Forecast forecast = WeatherModel.Forecast.builder()
                .temp("70")
                .feelLike("68")
                .minTemp("65")
                .maxTemp("75")
                .pressure("1000")
                .humidity("55")
                .build();
        WeatherModel weatherModel = WeatherModel.builder()
                .cityName("Austin")
                .zipCode("73301")
                .current(forecast)
                .hitExternalApi(true)
                .build();

        when(weatherService.getCurrentWeather("73301")).thenReturn(weatherModel);

        mockMvc.perform(get("/weather/current").param("zipCode", " 73301 "))
                .andExpect(status().isOk())
                .andExpect(view().name("weather"))
                .andExpect(model().attribute("zipCode", "73301"))
                .andExpect(model().attribute("currentWeather", weatherModel));

        verify(weatherService).getCurrentWeather("73301");
    }
}
