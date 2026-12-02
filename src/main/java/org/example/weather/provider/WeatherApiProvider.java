package org.example.weather.provider;


import org.example.weather.model.WeatherObservation;
import org.example.weather.provider.dto.WeatherApiResponseDto;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import org.springframework.context.annotation.Profile;

@Component
@Profile("!offline")
public class WeatherApiProvider implements WeatherProvider {

    private final RestClient restClient;
    private final WeatherApiProperties properties;
    private final WeatherApiMapper mapper;

    public WeatherApiProvider(
            @Qualifier("weatherApiRestClient") RestClient restClient,
            WeatherApiProperties properties,
            WeatherApiMapper mapper) {

        this.restClient = restClient;
        this.properties = properties;
        this.mapper = mapper;
    }

    @Override
    public WeatherObservation getCurrentWeather(
            double latitude,
            double longitude) {

        try {
            WeatherApiResponseDto response = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/current.json")
                            .queryParam("key", properties.apiKey())
                            .queryParam("q", latitude + "," + longitude)
                            .build())
                    .retrieve()
                    .body(WeatherApiResponseDto.class);

            return mapper.toObservation(response);

        } catch (RestClientResponseException ex) {

            throw new WeatherProviderException(
                    "WeatherAPI returned HTTP status: "
                            + ex.getStatusCode(),
                    ex
            );

        } catch (ResourceAccessException ex) {

            throw new WeatherProviderException(
                    "Could not connect to WeatherAPI",
                    ex
            );
        }
    }
}