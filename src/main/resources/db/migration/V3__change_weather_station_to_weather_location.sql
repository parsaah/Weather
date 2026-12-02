ALTER TABLE weather_station
    RENAME TO weather_location;

ALTER TABLE weather_location
DROP COLUMN station_code;

ALTER TABLE weather_location
DROP COLUMN flight_category;

ALTER TABLE weather_location
DROP COLUMN elevation;

ALTER TABLE weather_location
    ADD COLUMN region VARCHAR(255),
    ADD COLUMN country VARCHAR(100),
    ADD COLUMN feels_like DOUBLE PRECISION,
    ADD COLUMN humidity INTEGER,
    ADD COLUMN precipitation DOUBLE PRECISION,
    ADD COLUMN cloud INTEGER,
    ADD COLUMN uv DOUBLE PRECISION,
    ADD COLUMN condition_icon VARCHAR(500);

ALTER TABLE weather_location
ALTER COLUMN visibility TYPE DOUBLE PRECISION
    USING CASE
        WHEN visibility ~ '^[0-9]+(\.[0-9]+)?$'
            THEN visibility::DOUBLE PRECISION
        ELSE NULL
END;