package org.example.weather.provider;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.example.weather.model.WeatherObservation;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class WeatherApiProviderTest {

    @Autowired
    private WeatherProvider weatherProvider;

    @Test
    void shouldGetCurrentWeather() {

        WeatherObservation observation =
                weatherProvider.getCurrentWeather(
                        35.6892,
                        51.3890
                );

        assertNotNull(observation);
        assertNotNull(observation.temperature());
        assertNotNull(observation.weatherCondition());

        System.out.println(observation);
    }
}