package com.example.safetyalerts;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "alerts.viewer.password=local-integration-test-only")
@AutoConfigureMockMvc
class StationApiTests {
    @Autowired MockMvc mvc;

    private String authorization() {
        return "Basic " + Base64.getEncoder().encodeToString(
                "viewer:local-integration-test-only".getBytes(StandardCharsets.UTF_8));
    }

    @Test void rejectsUnauthenticatedRequest() throws Exception {
        mvc.perform(get("/api/v1/stations")).andExpect(status().isUnauthorized());
    }

    @Test void listsAggregatesWithoutPersonalFields() throws Exception {
        mvc.perform(get("/api/v1/stations").header("Authorization", authorization()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].stationNumber").value(1))
                .andExpect(jsonPath("$[0].residents").value(2))
                .andExpect(jsonPath("$[0].adults").value(1))
                .andExpect(jsonPath("$[0].children").value(1))
                .andExpect(jsonPath("$[0].email").doesNotExist())
                .andExpect(jsonPath("$[0].medications").doesNotExist());
    }

    @Test void findsStation() throws Exception {
        mvc.perform(get("/api/v1/stations/2").header("Authorization", authorization()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.residents").value(3));
    }

    @Test void missingStationReturns404() throws Exception {
        mvc.perform(get("/api/v1/stations/99").header("Authorization", authorization()))
                .andExpect(status().isNotFound());
    }

    @Test void rejectsInvalidStationNumber() throws Exception {
        mvc.perform(get("/api/v1/stations/0").header("Authorization", authorization()))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/api/v1/stations/invalid").header("Authorization", authorization()))
                .andExpect(status().isBadRequest());
    }

    @Test void blocksLegacyPersonalDataEndpoint() throws Exception {
        mvc.perform(get("/apiPerson/person").header("Authorization", authorization()))
                .andExpect(status().isForbidden());
    }

    @Test void rejectsIncorrectCredentials() throws Exception {
        mvc.perform(get("/api/v1/stations").header("Authorization", "Basic " +
                Base64.getEncoder().encodeToString("viewer:wrong".getBytes(StandardCharsets.UTF_8))))
                .andExpect(status().isUnauthorized());
    }
}
