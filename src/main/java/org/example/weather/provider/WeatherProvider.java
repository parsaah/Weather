package org.example.weather.provider;

import org.example.weather.model.WeatherObservation;

public interface WeatherProvider {

    WeatherObservation getCurrentWeather(
            double latitude,
            double longitude
    );
}
