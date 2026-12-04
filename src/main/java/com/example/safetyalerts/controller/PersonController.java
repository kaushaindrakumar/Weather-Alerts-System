package com.example.safetyalerts.controller;

import com.example.safetyalerts.dto.StationSummary;
import com.example.safetyalerts.service.StationService;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@Validated
@RequestMapping("/api/v1/stations")
public class PersonController {
    private final StationService service;

    public PersonController(StationService service) {
        this.service = service;
    }

    @GetMapping
    public List<StationSummary> summaries() {
        return service.summaries();
    }

    @GetMapping("/{stationNumber}")
    public StationSummary summary(@PathVariable("stationNumber") @Positive int stationNumber) {
        return service.summary(stationNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Station not found"));
    }
}
