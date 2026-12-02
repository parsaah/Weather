
package org.example.weather.provider;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.example.weather.model.WeatherObservation;

import java.time.Instant;

@Component
@Profile("offline")
public class MockWeatherProvider implements WeatherProvider {

    @Override
    public WeatherObservation getCurrentWeather(
            double latitude,
            double longitude) {

        return new WeatherObservation(
                "Offline Mock",
                "Test Region",
                "Test Country",
                latitude,
                longitude,
                24.5,                 // temperature
                25.0,                 // feelsLike
                15.0,                 // dewPoint
                55,                   // humidity
                180.0,                  // windDirection
                12,                 // windSpeed
                18.0,                 // windGust
                1012.0,               // pressure
                0.0,                  // precipitation
                20,                   // cloud
                5.0,                  // uv
                10.0,                 // visibility
                "Partly cloudy",
                "mock:partly-cloudy",
                Instant.now()
        );
    }
}
