package org.example.weather.provider;

import org.example.weather.model.WeatherObservation;
import org.example.weather.provider.dto.WeatherApiResponseDto;
import org.example.weather.provider.dto.WeatherConditionDto;
import org.example.weather.provider.dto.WeatherCurrentDto;
import org.example.weather.provider.dto.WeatherLocationDto;

import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class WeatherApiMapper {

    public WeatherObservation toObservation(
            WeatherApiResponseDto response) {

        if (response == null
                || response.location() == null
                || response.current() == null) {

            throw new WeatherProviderException(
                    "Invalid response received from WeatherAPI"
            );
        }

        WeatherLocationDto location = response.location();
        WeatherCurrentDto current = response.current();

        WeatherConditionDto condition = current.condition();

        Instant observedAt = current.lastUpdatedEpoch() != null
                ? Instant.ofEpochSecond(current.lastUpdatedEpoch())
                : null;

        return new WeatherObservation(
                location.name(),
                location.region(),
                location.country(),
                location.lat(),
                location.lon(),
                current.temperature(),
                current.feelsLike(),
                current.dewPoint(),
                current.humidity(),
                current.windSpeed(),
                current.windDirection(),
                current.windGust(),
                current.pressure(),
                current.precipitation(),
                current.cloud(),
                current.uv(),
                current.visibility(),
                condition != null ? condition.text() : null,
                condition != null ? condition.icon() : null,
                observedAt
        );
    }
}
