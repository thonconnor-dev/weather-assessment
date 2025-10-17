package com.assessment.weatherforecast.controller;

import com.assessment.weatherforecast.exception.WeatherCustomException;
import com.assessment.weatherforecast.model.WeatherModel;
import com.assessment.weatherforecast.service.WeatherService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@AllArgsConstructor
@Slf4j
public class WeatherController {
    private final WeatherService weatherService;

    @GetMapping("/weather/current")
    public String getCurrentWeather(@RequestParam(required = true) String zipCode, Model model) {
        String normalizedZip = zipCode == null ? "" : zipCode.trim();
        model.addAttribute("zipCode", normalizedZip);
        log.info("zip code input : {}", normalizedZip);
        if (normalizedZip.isEmpty()) {
            log.error("zip code is missing");
            model.addAttribute("zipCodeError", "Zip code is required.");
            return "weather";
        }
        if (!normalizedZip.matches("\\d+")) {
            log.error("zip code not contain digits only");
            model.addAttribute("zipCodeError", "Zip code must contain digits only.");
            return "weather";
        }
        WeatherModel weatherModel = null;
        try {
            weatherModel = weatherService.getCurrentWeather(normalizedZip);
        } catch (WeatherCustomException ex) {
            model.addAttribute("zipCodeError", "Zip code is invalid.");
            return "weather";
        }
        if (weatherModel != null) {
            model.addAttribute("currentWeather", weatherModel);
            model.addAttribute("cachingState",
                    weatherModel.isHitExternalApi() ? "this data fetched from external api"
                            : "this data fetched from cache");
        }
        return "weather";
    }

    @GetMapping("/")
    public String defaultWeather(Model model) {
        model.addAttribute("zipCode", "");
        return "weather";
    }
}
