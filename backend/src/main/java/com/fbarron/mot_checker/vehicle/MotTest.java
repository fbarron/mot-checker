package com.fbarron.mot_checker.vehicle;

import java.time.LocalDate;
import java.util.List;

public record MotTest(LocalDate completedDate, String result, Integer odometer, String odometerUnit, String odometerResultType, LocalDate expiryDate, String motTestNumber, String registrationAtTimeOfTest, List<Defect> defects) {

}
