package org.example.weather.service;

import jakarta.persistence.EntityNotFoundException;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.example.weather.dto.CreateWeatherLocationRequest;
import org.example.weather.dto.WeatherLocationResponse;
import org.example.weather.entity.WeatherLocation;
import org.example.weather.mapper.WeatherLocationMapper;
import org.example.weather.repository.WeatherLocationRepository;
import org.example.weather.dto.GeoJsonFeature;
import org.example.weather.dto.GeoJsonFeatureCollection;
import org.example.weather.mapper.WeatherGeoJsonMapper;

import java.util.List;
import java.util.UUID;

@Service
public class WeatherLocationService {

    private final WeatherLocationRepository repository;
    private final WeatherLocationMapper mapper;
    private final WeatherGeoJsonMapper geoJsonMapper;

    private static final GeometryFactory GEOMETRY_FACTORY =
            new GeometryFactory(new PrecisionModel(), 4326);

    public WeatherLocationService(
            WeatherLocationRepository repository,
            WeatherLocationMapper mapper,
            WeatherGeoJsonMapper geoJsonMapper) {
        this.repository = repository;
        this.mapper = mapper;
        this.geoJsonMapper = geoJsonMapper;
    }

    @Transactional
    public WeatherLocationResponse createLocation(
            CreateWeatherLocationRequest request) {

        Point point = GEOMETRY_FACTORY.createPoint(
                new Coordinate(request.longitude(), request.latitude())
        );

        WeatherLocation location = WeatherLocation.builder()
                .name(request.name())
                .location(point)
                .build();

        WeatherLocation savedLocation = repository.save(location);

        return mapper.toResponse(savedLocation);
    }

    @Transactional(readOnly = true)
    public List<WeatherLocationResponse> getAllLocations() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional
    public void deleteLocation(UUID id) {

        WeatherLocation location = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Weather location not found: " + id
                ));

        repository.delete(location);
    }


    @Transactional(readOnly = true)
    public GeoJsonFeatureCollection getGeoJson() {

        List<GeoJsonFeature> features = repository.findAll()
                .stream()
                .map(geoJsonMapper::toFeature)
                .toList();

        return new GeoJsonFeatureCollection(
                "FeatureCollection",
                features
        );
    }

}