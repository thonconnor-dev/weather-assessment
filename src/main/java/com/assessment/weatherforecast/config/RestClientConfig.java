package com.assessment.weatherforecast.config;

import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.http.client.ClientHttpRequestFactorySettings;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestClientConfig {

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder,
            @Value("${rest.config.connect-timeout-second:3600}") long connectTimeoutInSeconds,
            @Value("${rest.config.read-timeout-second:3600}") long readTimeoutInSeconds) {
        return builder.requestFactorySettings(ClientHttpRequestFactorySettings.defaults()
                .withConnectTimeout(Duration.ofSeconds(5)).withReadTimeout(Duration.ofSeconds(5)))
                .defaultHeader("Accept", "application/json").build();
    }
}
