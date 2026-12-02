package org.example.weather.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.locationtech.jts.geom.Point;
import org.example.weather.model.WeatherObservation;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "weather_location")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeatherLocation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name")
    private String name;

    @Column(name = "region")
    private String region;

    @Column(name = "country")
    private String country;

    @Column(
            name = "location",
            nullable = false,
            columnDefinition = "geometry(Point,4326)"
    )
    private Point location;

    @Column(name = "temperature")
    private Double temperature;

    @Column(name = "feels_like")
    private Double feelsLike;

    @Column(name = "dew_point")
    private Double dewPoint;

    @Column(name = "humidity")
    private Integer humidity;

    @Column(name = "wind_direction")
    private Integer windDirection;

    @Column(name = "wind_speed")
    private Double windSpeed;

    @Column(name = "wind_gust")
    private Double windGust;

    @Column(name = "pressure")
    private Double pressure;

    @Column(name = "precipitation")
    private Double precipitation;

    @Column(name = "cloud")
    private Integer cloud;

    @Column(name = "uv")
    private Double uv;

    @Column(name = "visibility")
    private Double visibility;

    @Column(name = "weather_condition")
    private String weatherCondition;

    @Column(name = "condition_icon")
    private String conditionIcon;

    @Column(name = "observed_at")
    private Instant observedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;


    public void updateWeather(WeatherObservation observation) {
        if (observation == null) {
            throw new IllegalArgumentException(
                    "Weather observation cannot be null"
            );
        }

        this.region = observation.region();
        this.country = observation.country();

        this.temperature = observation.temperature();
        this.feelsLike = observation.feelsLike();
        this.dewPoint = observation.dewPoint();

        this.humidity = observation.humidity();
        this.windDirection = observation.windDirection();
        this.windSpeed = observation.windSpeed();
        this.windGust = observation.windGust();

        this.pressure = observation.pressure();
        this.precipitation = observation.precipitation();
        this.cloud = observation.cloud();
        this.uv = observation.uv();
        this.visibility = observation.visibility();

        this.weatherCondition = observation.weatherCondition();
        this.conditionIcon = observation.conditionIcon();
        this.observedAt = observation.observedAt();
    }
}