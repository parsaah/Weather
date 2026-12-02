package org.example.weather.mapper;

import org.junit.jupiter.api.Test;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.example.weather.entity.WeatherLocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WeatherLocationMapperTest {

    private final WeatherLocationMapper mapper =
            new WeatherLocationMapperImpl();

    @Test
    void shouldMapLocationCoordinatesCorrectly() {

        GeometryFactory geometryFactory = new GeometryFactory();

        WeatherLocation location = WeatherLocation.builder()
                .name("Jamshidiyeh Park")
                .location(
                        geometryFactory.createPoint(
                                new Coordinate(51.4372, 35.8275)
                        )
                )
                .build();

        var response = mapper.toResponse(location);

        assertEquals(35.8275, response.latitude());
        assertEquals(51.4372, response.longitude());
    }
}