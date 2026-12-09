package com.ua.runstore.config;

import com.ua.runstore.domain.RunningGear;
import com.ua.runstore.domain.SpecItem;
import com.ua.runstore.repository.GearRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
public class GearSeeder implements ApplicationRunner {

    private final GearRepository repository;

    public GearSeeder(GearRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (repository.count() > 0) {
            return;
        }

        repository.save(new RunningGear(
                null,
                "Garmin Forerunner 55",
                "Garmin",
                "GPS-годинники",
                new BigDecimal("8499.00"),
                "Легкий біговий GPS-годинник.",
                "/images/forerunner55.jpg",
                List.of("/images/forerunner55.jpg"),
                List.of(new SpecItem("Вага", "37 г"))
        ));
    }
}
