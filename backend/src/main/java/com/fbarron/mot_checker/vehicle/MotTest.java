package com.fbarron.mot_checker.vehicle;

import java.time.LocalDate;
import java.util.List;

public record MotTest(LocalDate completedDate, String result, int odometerMiles, List<String> defects) {

}
