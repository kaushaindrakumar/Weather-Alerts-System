package com.example.safetyalerts.controller;

import com.example.safetyalerts.model.Person;
import com.example.safetyalerts.repository.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInsertion implements CommandLineRunner {
    private final PersonRepository repository;

    public DataInsertion(PersonRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() != 0) return;
        repository.saveAll(List.of(
            example(1, 30, 1), example(2, 12, 1),
            example(3, 45, 2), example(4, 22, 2), example(5, 8, 2)
        ));
    }

    private Person example(int number, int age, int station) {
        return new Person("Example", "Resident" + number, age,
                "Synthetic Address " + station, "Demo City", 0,
                "resident" + number + "@example.invalid", station, List.of(), List.of());
    }
}
