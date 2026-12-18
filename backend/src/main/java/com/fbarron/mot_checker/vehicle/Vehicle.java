package com.fbarron.mot_checker.vehicle;

import java.util.List;

public record Vehicle(String registration, String make, String model, String colour, String fuelType, List<MotTest> motTests) {
}
