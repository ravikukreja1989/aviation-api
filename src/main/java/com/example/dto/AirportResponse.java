package com.example.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AirportResponse {
    private String icao;
    private String iata;
    private String name;
    private String city;
    private String country;
    private Double latitude;
    private Double longitude;
}
