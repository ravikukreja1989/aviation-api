package com.example.controller;

import com.example.dto.AirportResponse;
import com.example.service.AirportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/airports")
@RequiredArgsConstructor
public class AirportController {

    private final AirportService service;

    @GetMapping("/{icao}")
    public ResponseEntity<AirportResponse> getAirport(@PathVariable String icao) {
        return ResponseEntity.ok(service.getAirport(icao));
    }
}
