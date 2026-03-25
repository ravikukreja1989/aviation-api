package com.example;

import org.junit.jupiter.api.Test;
import com.example.dto.AirportResponse;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import org.springframework.boot.test.mock.mockito.MockBean;
import com.example.provider.AirportProvider;


@SpringBootTest
@AutoConfigureMockMvc
public class AirportIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private AirportProvider provider;

    @Test
    void testAirport() throws Exception {
    	AirportResponse mockResponse = AirportResponse.builder()
                .icao("KJFK")
                .iata("JFK")
                .name("John F Kennedy International Airport")
                .city("New York")
                .country("USA")
                .latitude(40.6413)
                .longitude(-73.7781)
                .build();

        Mockito.when(provider.fetchAirport("KJFK"))
                .thenReturn(mockResponse);

        mockMvc.perform(get("/api/v1/airports/KJFK"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.icao").value("KJFK"));
    }
   
}
