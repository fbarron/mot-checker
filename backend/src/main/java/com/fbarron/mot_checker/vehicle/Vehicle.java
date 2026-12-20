package com.fbarron.mot_checker.vehicle;

import java.time.LocalDate;
import java.util.List;

public record Vehicle(String registration, String make, String model, String colour, String fuelType, Integer engineSizeCc, LocalDate firstUsedDate, LocalDate registrationDate, LocalDate manufactureDate, LocalDate motTestDueDate, String hasOutstandingRecall, List<MotTest> motTests) {
}
