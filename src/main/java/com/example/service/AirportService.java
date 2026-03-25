package com.example.service;

import com.example.dto.AirportResponse;
import com.example.provider.AirportProvider;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AirportService {

    private final AirportProvider provider;

    @CircuitBreaker(name = "aviationApi", fallbackMethod = "fallback")
    @Retry(name = "aviationApi")
    public AirportResponse getAirport(String icao) {
        log.info("Fetching airport {}", icao);
        return provider.fetchAirport(icao);
    }

    public AirportResponse fallback(String icao, Throwable ex) {
        log.error("Fallback triggered for {}", icao, ex);
        throw new RuntimeException("External service unavailable");
    }
}
