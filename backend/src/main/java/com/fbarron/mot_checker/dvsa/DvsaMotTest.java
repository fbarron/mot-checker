package com.fbarron.mot_checker.dvsa;

import com.fbarron.mot_checker.vehicle.Defect;
import com.fbarron.mot_checker.vehicle.MotTest;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public record DvsaMotTest(
        OffsetDateTime completedDate,
        String testResult,
        String odometerValue,
        String odometerUnit,
        String odometerResultType,
        LocalDate expiryDate,
        String motTestNumber,
        String registrationAtTimeOfTest,
        List<DvsaDefect> defects
) {
    public MotTest toMotTest() {
       // Converts DVSA defects to my defects
        List<Defect> converted = new ArrayList<>();
        if (defects != null) {
            for (DvsaDefect d : defects) {
                converted.add(new Defect(d.type(), d.text(), d.dangerous()));
            }
        }

        return new MotTest(
                completedDate.toLocalDate(),           // keep the date only not the time.
                testResult,
                toInteger(odometerValue),              // turns String into Int
                odometerUnit,
                odometerResultType,
                expiryDate,
                motTestNumber,
                registrationAtTimeOfTest,
                converted
        );
    }

    static Integer toInteger(String text) {
        if (text != null && text.matches("\\d+")) {    // \\d+ = "one or more digits"
            return Integer.parseInt(text);
        }
        return null;
    }
}