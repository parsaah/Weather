package org.example.weather.service;

import org.example.weather.entity.WeatherLocation;
import org.example.weather.model.WeatherObservation;
import org.example.weather.provider.WeatherProvider;
import org.example.weather.repository.WeatherLocationRepository;
import org.locationtech.jts.geom.Point;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class WeatherSyncService {

    private static final Logger log =
            LoggerFactory.getLogger(WeatherSyncService.class);

    private final WeatherLocationRepository repository;
    private final WeatherProvider weatherProvider;

    public WeatherSyncService(
            WeatherLocationRepository repository,
            WeatherProvider weatherProvider) {

        this.repository = repository;
        this.weatherProvider = weatherProvider;
    }

    public WeatherSyncResult syncAll() {

        List<WeatherLocation> locations = repository.findAll();

        int succeeded = 0;
        int failed = 0;

        List<UUID> failedLocationIds = new ArrayList<>();

        log.info("Starting weather sync for {} locations", locations.size());

        for (WeatherLocation location : locations) {

            try {
                syncLocation(location);
                succeeded++;

            } catch (Exception ex) {

                failed++;
                failedLocationIds.add(location.getId());

                log.error(
                        "Weather sync failed for location id: {}",
                        location.getId(),
                        ex
                );
            }
        }

        log.info(
                "Weather sync completed. Total: {}, Succeeded: {}, Failed: {}",
                locations.size(),
                succeeded,
                failed
        );

        return new WeatherSyncResult(
                locations.size(),
                succeeded,
                failed,
                List.copyOf(failedLocationIds)
        );
    }

    private void syncLocation(WeatherLocation location) {

        Point point = location.getLocation();

        if (point == null) {
            throw new IllegalStateException(
                    "Location geometry is null: " + location.getId()
            );
        }

        // JTS: X = Longitude, Y = Latitude
        double longitude = point.getX();
        double latitude = point.getY();

        // Fetch current weather from external provider
        WeatherObservation observation =
                weatherProvider.getCurrentWeather(latitude, longitude);

        // Update existing entity
        location.updateWeather(observation);

        // Save updated entity
        repository.save(location);

        log.info(
                "Weather synced successfully for location id: {}",
                location.getId()
        );
    }
}