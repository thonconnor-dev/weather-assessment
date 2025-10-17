package com.assessment.weatherforecast.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import com.assessment.weatherforecast.model.CurrentWeatherResponse;
import com.assessment.weatherforecast.model.WeatherModel;
import org.junit.jupiter.api.Test;

class WeatherMapperTest {

    private final WeatherMapper mapper = new WeatherMapper();

    @Test
    void map_whenAllDataPresent_populatesWeatherModel() {
        CurrentWeatherResponse.MainWeather mainWeather = new CurrentWeatherResponse.MainWeather();
        mainWeather.setTemp("70");
        mainWeather.setFeelLike("68");
        mainWeather.setMinTemp("65");
        mainWeather.setMaxTemp("75");
        mainWeather.setPressure("1000");
        mainWeather.setHumidity("55");

        CurrentWeatherResponse response = new CurrentWeatherResponse();
        response.setName("Austin");
        response.setMain(mainWeather);

        WeatherModel result = mapper.map("73301", response);

        assertThat(result.getCityName()).isEqualTo("Austin");
        assertThat(result.getZipCode()).isEqualTo("73301");
        assertThat(result.getCurrent()).isNotNull();
        assertThat(result.getCurrent().getTemp()).isEqualTo("70");
        assertThat(result.getCurrent().getFeelLike()).isEqualTo("68");
        assertThat(result.getCurrent().getMinTemp()).isEqualTo("65");
        assertThat(result.getCurrent().getMaxTemp()).isEqualTo("75");
        assertThat(result.getCurrent().getPressure()).isEqualTo("1000");
        assertThat(result.getCurrent().getHumidity()).isEqualTo("55");
        assertThat(result.isHitExternalApi()).isTrue();
    }

    @Test
    void map_whenMainSectionMissing_setsCurrentToNull() {
        CurrentWeatherResponse response = new CurrentWeatherResponse();
        response.setName("Austin");
        response.setMain(null);

        WeatherModel result = mapper.map("73301", response);

        assertThat(result.getCurrent()).isNull();
        assertThat(result.getCityName()).isEqualTo("Austin");
        assertThat(result.getZipCode()).isEqualTo("73301");
    }
}
