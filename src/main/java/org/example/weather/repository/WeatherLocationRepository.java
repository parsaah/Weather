package org.example.weather.repository;

import org.example.weather.entity.WeatherLocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WeatherLocationRepository
        extends JpaRepository<WeatherLocation, UUID> {
}