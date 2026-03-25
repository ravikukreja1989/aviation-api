package com.example.provider;

import com.example.dto.AirportResponse;

public interface AirportProvider {
    AirportResponse fetchAirport(String icao);
}
