package com.fbarron.mot_checker.vehicle;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class VehicleService {
    public Optional<Vehicle> findByRegistration(String registration) {
        String reg = registration.toUpperCase(Locale.ROOT).replace(" ", "");

        if (reg.equals("DEMO123")) {
            MotTest passed = new MotTest(LocalDate.of(2025, 3, 14), "PASSED", 84000, List.of());

            MotTest failed = new MotTest(LocalDate.of(2024, 3, 10), "FAILED", 72500, List.of("Bald tyres", "Corrosion"));

            Vehicle vehicle = new Vehicle("DEMO123", "FORD", "FOCUS", "BLUE", "PETROL", List.of(passed, failed));

            return Optional.of(vehicle);
        }
        return Optional.empty();
    }
}
