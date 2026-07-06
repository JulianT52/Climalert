package com.climalert.demo.service;

import com.climalert.demo.dto.WeatherApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class WeatherApiClient {
    private static final Logger log = LoggerFactory.getLogger(WeatherApiClient.class);
    private final RestClient restClient;

    @Value("${climalert.weather-api.url}")
    private String apiUrl;

    @Value("${climalert.weather-api.key}")
    private String apiKey;

    @Value("${climalert.weather-api.location}")
    private String localizacion;

    public WeatherApiClient() {
        this.restClient = RestClient.create();
    }

    public WeatherApiResponse encontrarClima() {
        String uri = UriComponentsBuilder.fromHttpUrl(apiUrl)
                .queryParam("key", apiKey)
                .queryParam("q", localizacion)
                .toUriString();

        log.info("Buscando el clima en: {}", localizacion);
        
        try {
            return restClient.get()
                    .uri(uri)
                    .retrieve()
                    .body(WeatherApiResponse.class);
        } catch (Exception e) {
            log.error("No se pudo encontrar el detalle del clima: {}", e.getMessage(), e);
            return null;
        }
    }
}
