package org.example.weather.provider.dto;

public record WeatherApiResponseDto(
        WeatherLocationDto location,
        WeatherCurrentDto current
) {
}
