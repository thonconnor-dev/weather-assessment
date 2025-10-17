package com.assessment.weatherforecast.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.ToString;

@Builder
@ToString
public class WeatherModel {
    private String cityName;
    private String zipCode;
    private Forecast current;
    @JsonIgnore
    private boolean hitExternalApi;

    public WeatherModel() {}

    public WeatherModel(String cityName, String zipCode, Forecast current, boolean hitExternalApi) {
        this.cityName = cityName;
        this.zipCode = zipCode;
        this.current = current;
        this.hitExternalApi = hitExternalApi;
    }

    public String getCityName() {
        return cityName;
    }



    public String getZipCode() {
        return zipCode;
    }



    public Forecast getCurrent() {
        return current;
    }

    @Builder
    @ToString
    public static class Forecast {
        private String temp;
        private String feelLike;
        private String minTemp;
        private String maxTemp;
        private String pressure;
        private String humidity;

        public Forecast() {}

        public Forecast(String temp, String feelLike, String minTemp, String maxTemp,
                String pressure, String humidity) {
            this.temp = temp;
            this.feelLike = feelLike;
            this.minTemp = minTemp;
            this.maxTemp = maxTemp;
            this.pressure = pressure;
            this.humidity = humidity;
        }

        public String getTemp() {
            return temp;
        }

        public String getFeelLike() {
            return feelLike;
        }

        public String getMinTemp() {
            return minTemp;
        }

        public String getMaxTemp() {
            return maxTemp;
        }

        public String getPressure() {
            return pressure;
        }

        public String getHumidity() {
            return humidity;
        }


    }



    public boolean isHitExternalApi() {
        return hitExternalApi;
    }
}
