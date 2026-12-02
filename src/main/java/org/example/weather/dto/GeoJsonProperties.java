
package org.example.weather.dto;

import java.time.Instant;
import java.util.UUID;

public record GeoJsonProperties(
        UUID id,
        String name,
        String region,
        String country,

        Double temperature,
        Double feelsLike,
        Double dewPoint,
        Integer humidity,

        Integer windDirection,
        Double windSpeed,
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
