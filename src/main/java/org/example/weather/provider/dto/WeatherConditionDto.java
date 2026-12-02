package org.example.weather.provider.dto;

public record WeatherConditionDto(
        String text,
        String icon,
        Integer code
) {
}