
package org.example.weather.mapper;

import org.locationtech.jts.geom.Point;
import org.mapstruct.Mapper;

import org.example.weather.dto.GeoJsonFeature;
import org.example.weather.dto.GeoJsonGeometry;
import org.example.weather.dto.GeoJsonProperties;
import org.example.weather.entity.WeatherLocation;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WeatherGeoJsonMapper {

    // Maps all matching weather fields from Entity to Properties
    GeoJsonProperties toProperties(WeatherLocation location);

    // Builds a GeoJSON Feature
    default GeoJsonFeature toFeature(WeatherLocation location) {

        return new GeoJsonFeature(
                "Feature",
                toGeometry(location.getLocation()),
                toProperties(location)
        );
    }

    // GeoJSON coordinate order: longitude, latitude
    default GeoJsonGeometry toGeometry(Point point) {

        return new GeoJsonGeometry(
                "Point",
                List.of(point.getX(), point.getY())
        );
    }
}
