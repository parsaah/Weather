
package org.example.weather.dto;

public record GeoJsonFeature(
        String type,
        GeoJsonGeometry geometry,
        GeoJsonProperties properties
) {
}
