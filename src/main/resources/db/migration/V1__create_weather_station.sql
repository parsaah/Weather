CREATE TABLE weather_station (
    id UUID PRIMARY KEY,

    station_code VARCHAR(20) NOT NULL,
    name VARCHAR(255),

    location geometry(Point, 4326) NOT NULL,

    temperature DOUBLE PRECISION,
    dew_point DOUBLE PRECISION,

    wind_direction INTEGER,
    wind_speed DOUBLE PRECISION,
    wind_gust DOUBLE PRECISION,

    visibility VARCHAR(50),
    pressure DOUBLE PRECISION,

    weather_condition VARCHAR(255),
    flight_category VARCHAR(20),

    elevation DOUBLE PRECISION,

    observed_at TIMESTAMP NOT NULL,

    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE INDEX idx_weather_station_location
    ON weather_station
    USING GIST (location);

CREATE INDEX idx_weather_station_code
    ON weather_station (station_code)