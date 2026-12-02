package org.example.weather.service;

import org.example.weather.repository.WeatherLocationRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class WeatherSyncServiceTest {

    @Autowired
    private WeatherSyncService syncService;

    @Autowired
    private WeatherLocationRepository repository;

    @Test
    void shouldSyncAllWeatherLocations() {

        int totalLocations = (int) repository.count();

        WeatherSyncResult result = syncService.syncAll();

        System.out.println("Sync result: " + result);

        assertEquals(totalLocations, result.total());
        assertEquals(
                totalLocations,
                result.succeeded() + result.failed()
        );

        assertTrue(result.succeeded() > 0);
    }
}