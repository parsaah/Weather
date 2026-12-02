package org.example.weather.provider.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WeatherLocationDto(

        double lat,
        double lon,

        String name,
        String region,
        String country,

        @JsonProperty("tz_id")
        String timezone,

        @JsonProperty("localtime_epoch")
        Long localtimeEpoch
) {
}
