package org.example.weather.model;

import java.time.Instant;

public record WeatherObservation(

        String name,
        String region,
        String country,

        double latitude,
        double longitude,

        Double temperature,
        Double feelsLike,
        Double dewPoint,

        Integer humidity,

        Double windSpeed,
        Integer windDirection,
        Double windGust,

        Double pressure,
        Double precipitation,

        Integer cloud,
        Double uv,
        Double visibility,

        String weatherCondition,
        String conditionIcon,

        Instant observedAt
) {
}

