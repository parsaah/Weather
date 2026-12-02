package org.example.weather.provider;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.time.Duration;

@ConfigurationProperties(prefix = "weather.provider.weather-api")
public record WeatherApiProperties(

        String baseUrl,

        String apiKey,

        @DefaultValue("3s")
        Duration connectTimeout,

        @DefaultValue("10s")
        Duration readTimeout

) {
}