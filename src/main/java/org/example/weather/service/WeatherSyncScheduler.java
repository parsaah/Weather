package org.example.weather.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class WeatherSyncScheduler {

    private static final Logger log =
            LoggerFactory.getLogger(WeatherSyncScheduler.class);

    private final WeatherSyncService weatherSyncService;

    public WeatherSyncScheduler(WeatherSyncService weatherSyncService) {
        this.weatherSyncService = weatherSyncService;
    }

    @Scheduled(
            fixedDelay = 15 * 60 * 1000L,
            initialDelay = 0
    )
    public void syncWeather() {

        log.info("Scheduled weather sync started");

        WeatherSyncResult result = weatherSyncService.syncAll();

        log.info("Scheduled weather sync finished: {}", result);
    }
}