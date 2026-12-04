package com.example.safetyalerts.service;

import com.example.safetyalerts.dto.StationSummary;
import com.example.safetyalerts.repository.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class StationService {
    private final PersonRepository repository;

    public StationService(PersonRepository repository) {
        this.repository = repository;
    }

    public List<StationSummary> summaries() {
        return repository.stationSummaries();
    }

    public Optional<StationSummary> summary(int stationNumber) {
        return repository.stationSummary(stationNumber).stream().findFirst();
    }
}
