package com.example.client;

import com.example.dto.AirportResponse;
import com.example.provider.AirportProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class AviationApiClient implements AirportProvider {

    private final WebClient webClient;

    @Override
    public AirportResponse fetchAirport(String icao) {
        Map<String, Object> response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/airports")
                        .queryParam("apt", icao)
                        .build())
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        return map(response, icao);
    }

    private AirportResponse map(Map<String, Object> data, String icao) {
        if (data == null || !data.containsKey(icao)) {
            throw new RuntimeException("Airport not found");
        }

        Map<String, Object> airport = ((List<Map<String, Object>>) data.get(icao)).get(0);

        return AirportResponse.builder()
                .icao(icao)
                .iata((String) airport.get("iata"))
                .name((String) airport.get("name"))
                .city((String) airport.get("city"))
                .country((String) airport.get("country"))
                .latitude((Double) airport.get("latitude"))
                .longitude((Double) airport.get("longitude"))
                .build();
    }
}
