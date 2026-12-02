package org.example.weather.service;

import org.example.weather.entity.WeatherLocation;
import org.example.weather.model.WeatherObservation;
import org.example.weather.provider.WeatherProvider;
import org.example.weather.repository.WeatherLocationRepository;

import org.junit.jupiter.api.Test;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.*;

@SpringBootTest
class WeatherSyncFailureTest {

    @Autowired
    private WeatherSyncService syncService;

    @Autowired
    private WeatherLocationRepository repository;

    @MockBean
    private WeatherProvider weatherProvider;

    private final GeometryFactory geometryFactory = new GeometryFactory();

    @Test
    void shouldContinueSyncWhenOneLocationFails() {

        // Arrange: Create three locations
        WeatherLocation location1 = createLocation("Location 1", 51.3381, 35.6997);
        WeatherLocation location2 = createLocation("Location 2", 51.3753, 35.7448);
        WeatherLocation location3 = createLocation("Location 3", 51.4637, 35.8186);

        repository.saveAll(List.of(location1, location2, location3));

        // Prepare successful provider response
        WeatherObservation observation1 = createObservation(20.0);
        WeatherObservation observation2 = createObservation(25.0);

        // Mock provider behavior
        when(weatherProvider.getCurrentWeather(35.6997, 51.3381))
                .thenReturn(observation1);

        when(weatherProvider.getCurrentWeather(35.7448, 51.3753))
                .thenReturn(observation2);

        when(weatherProvider.getCurrentWeather(35.8186, 51.4637))
                .thenThrow(new RuntimeException("Simulated provider failure"));

        // Act: Execute sync
        WeatherSyncResult result = syncService.syncAll();

        // Assert: Check sync result
        assertEquals(3, result.total());
        assertEquals(2, result.succeeded());
        assertEquals(1, result.failed());

        assertEquals(
                List.of(location3.getId()),
                result.failedLocationIds()
        );

        // Assert: Check database values
        WeatherLocation saved1 = repository.findById(location1.getId()).orElseThrow();
        WeatherLocation saved2 = repository.findById(location2.getId()).orElseThrow();
        WeatherLocation saved3 = repository.findById(location3.getId()).orElseThrow();

        assertEquals(20.0, saved1.getTemperature());
        assertEquals(25.0, saved2.getTemperature());

        assertNull(saved3.getTemperature());

        // Verify provider was called three times
        verify(weatherProvider, times(3)).getCurrentWeather(
                anyDouble(), anyDouble()
        );
    }

    private WeatherLocation createLocation(
            String name,
            double longitude,
            double latitude) {

        Point point = geometryFactory.createPoint(
                new Coordinate(longitude, latitude)
        );

        point.setSRID(4326);

        WeatherLocation location = new WeatherLocation();

        location.setName(name);
        location.setLocation(point);

        return location;
    }

    private WeatherObservation createObservation(double temperature) {

        return new WeatherObservation(
                "Test City",
                "Test Region",
                "Test Country",
                35.0,
                51.0,
                temperature,
                temperature + 2,
                10.0,
                50,
                180.0,
                12,
                15.0,
                1010.0,
                0.0,
                20,
                3.0,
                10.0,
                "Clear",
                "//cdn.weatherapi.com/test.png",
                Instant.now()
        );
    }
}