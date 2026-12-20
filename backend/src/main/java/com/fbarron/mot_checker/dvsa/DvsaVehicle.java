package com.fbarron.mot_checker.dvsa;

import com.fbarron.mot_checker.vehicle.MotTest;
import com.fbarron.mot_checker.vehicle.Vehicle;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public record DvsaVehicle(String registration, String make, String model, String primaryColour,
                          String fuelType, String engineSize, LocalDate firstUsedDate, LocalDate registrationDate,
                          LocalDate manufactureDate, LocalDate motTestDueDate, String hasOutstandingRecall,
                          List<DvsaMotTest> motTests) {

    public Vehicle toVehicle() {
        List<MotTest> tests = new ArrayList<>();
        if (motTests != null) {
            for (DvsaMotTest t : motTests) {
                tests.add(t.toMotTest());
            }
        }
        return new Vehicle(
                registration,
                make,
                model,
                primaryColour,
                fuelType,
                DvsaMotTest.toInteger(engineSize),
                firstUsedDate,
                registrationDate,
                manufactureDate,
                motTestDueDate,
                hasOutstandingRecall,
                tests
        );
    }

}
