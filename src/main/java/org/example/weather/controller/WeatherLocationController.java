package org.example.weather.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.example.weather.dto.CreateWeatherLocationRequest;
import org.example.weather.dto.WeatherLocationResponse;
import org.example.weather.service.WeatherLocationService;
import org.example.weather.dto.GeoJsonFeatureCollection;
import org.example.weather.service.WeatherSyncService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/weather/locations")
public class WeatherLocationController {

    private final WeatherLocationService weatherLocationService;
    private final WeatherSyncService weatherSyncService;

    public WeatherLocationController(
            WeatherLocationService weatherLocationService,
            WeatherSyncService weatherSyncService) {
        this.weatherLocationService = weatherLocationService;
        this.weatherSyncService = weatherSyncService;
    }

    @PostMapping
    public ResponseEntity<WeatherLocationResponse> createLocation(
            @Valid @RequestBody CreateWeatherLocationRequest request) {

        WeatherLocationResponse response =
                weatherLocationService.createLocation(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping
    public ResponseEntity<List<WeatherLocationResponse>> getAllLocations() {

        List<WeatherLocationResponse> locations =
                weatherLocationService.getAllLocations();

        return ResponseEntity.ok(locations);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLocation(
            @PathVariable UUID id) {

        weatherLocationService.deleteLocation(id);

        return ResponseEntity.noContent().build();
    }


    @GetMapping(value = "/geojson", produces = "application/geo+json")
    public ResponseEntity<GeoJsonFeatureCollection> getWeatherLocationsGeoJson() {

        GeoJsonFeatureCollection response =
                weatherLocationService.getGeoJson();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/sync_all")
    public ResponseEntity<GeoJsonFeatureCollection> syncWeatherData() {

        weatherSyncService.syncAll();

        GeoJsonFeatureCollection response =
                weatherLocationService.getGeoJson();

        return ResponseEntity.ok(response);
    }

}
