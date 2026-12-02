
package org.example.weather.dto;

import java.util.List;

public record GeoJsonGeometry(
        String type,
        List<Double> coordinates
) {
}
