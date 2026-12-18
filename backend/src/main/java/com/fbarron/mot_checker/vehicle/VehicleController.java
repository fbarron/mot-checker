package com.fbarron.mot_checker.vehicle;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @GetMapping("/{registration}")
    public ResponseEntity<Vehicle> getVehicle(@PathVariable String registration){
        String reg = registration.toUpperCase().replace(" ", "");

        if(reg.equals("DEMO123")) {

            MotTest passed = new MotTest(LocalDate.of(2025, 3, 14), "PASSED", 84000, List.of());

            MotTest failed = new MotTest(LocalDate.of(2024, 3, 10), "FAILED", 72500, List.of("Bald Tires", "Corrosion"));

            Vehicle vehicle = new Vehicle("DEMO123", "FORD", "FOCUS", "BLUE", "Petrol", List.of(passed, failed));

            return ResponseEntity.ok(vehicle);
        }
        return ResponseEntity.notFound().build();
    }
}
