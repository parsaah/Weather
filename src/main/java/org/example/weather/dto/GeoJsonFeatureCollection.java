
package org.example.weather.dto;

import java.util.List;

public record GeoJsonFeatureCollection(
        String type,
        List<GeoJsonFeature> features
) {
}
