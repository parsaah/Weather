package org.example.weather.mapper;

import org.locationtech.jts.geom.Point;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.example.weather.dto.WeatherLocationResponse;
import org.example.weather.entity.WeatherLocation;

@Mapper(componentModel = "spring")
public interface WeatherLocationMapper {

    @Mapping(
            target = "latitude",
            source = "location",
            qualifiedByName = "extractLatitude"
    )
    @Mapping(
            target = "longitude",
            source = "location",
            qualifiedByName = "extractLongitude"
    )
    WeatherLocationResponse toResponse(WeatherLocation location);


    @Named("extractLatitude")
    default Double extractLatitude(Point point) {
        return point == null ? null : point.getY();
    }


    @Named("extractLongitude")
    default Double extractLongitude(Point point) {
        return point == null ? null : point.getX();
    }
}