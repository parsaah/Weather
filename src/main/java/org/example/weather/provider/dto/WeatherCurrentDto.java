package org.example.weather.provider.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WeatherCurrentDto(

        @JsonProperty("last_updated_epoch")
        Long lastUpdatedEpoch,

        @JsonProperty("temp_c")
        Double temperature,

        @JsonProperty("feelslike_c")
        Double feelsLike,

        @JsonProperty("dewpoint_c")
        Double dewPoint,

        @JsonProperty("wind_kph")
        Double windSpeed,

        @JsonProperty("wind_degree")
        Integer windDirection,

        @JsonProperty("pressure_mb")
        Double pressure,

        @JsonProperty("precip_mm")
        Double precipitation,

        Integer humidity,

        Integer cloud,

        Double uv,

        @JsonProperty("gust_kph")
        Double windGust,

        @JsonProperty("vis_km")
        Double visibility,

        WeatherConditionDto condition
) {
}
