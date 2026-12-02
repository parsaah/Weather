package org.example.weather.service;

import java.util.List;
import java.util.UUID;

public record WeatherSyncResult(
        int total,
        int succeeded,
        int failed,
        List<UUID> failedLocationIds
) {
}