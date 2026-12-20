package com.fbarron.mot_checker.vehicle;

import com.fbarron.mot_checker.dvsa.DvsaClient;
import com.fbarron.mot_checker.dvsa.DvsaProperties;
import com.fbarron.mot_checker.dvsa.DvsaVehicle;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class VehicleService {

    private final DvsaClient dvsaClient;
    private final DvsaProperties props;

    public VehicleService(DvsaClient dvsaClient, DvsaProperties props) {
        this.dvsaClient = dvsaClient;
        this.props = props;
    }

    public Optional<Vehicle> findByRegistration(String registration) {
        String reg = registration.toUpperCase(Locale.ROOT).replace(" ", "");

        if (reg.equals("DEMO123")) {
            Vehicle vehicle = demoVehicle();

            return Optional.of(demoVehicle());
        }
        if (props.demoMode()) {
            return Optional.empty();
        }
        Optional<DvsaVehicle> found = dvsaClient.findVehicle(reg);
        if (found.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(found.get().toVehicle()); // Turns Dvsa format to mine
    }

    private static @NonNull Vehicle demoVehicle() {
        MotTest passed = new MotTest(
                LocalDate.of(2025, 3, 14),   // completedDate
                "PASSED",                    // result
                84000,                       // odometer
                "MI",                        // odometerUnit
                "READ",                      // odometerResultType
                LocalDate.of(2026, 3, 13),   // expiryDate: a year - 1 day
                "123456789012",              // motTestNumber
                "DEMO123",                   // registrationAtTimeOfTest
                List.of(new Defect("ADVISORY", "Nearside rear tyre worn close to legal limit", false))
        );

        MotTest failed = new MotTest(
                LocalDate.of(2024, 3, 10),
                "FAILED",
                72500,
                "MI",
                "READ",
                null,                        // a FAILED test = no new expiry date
                "210987654321",
                "DEMO123",
                List.of(
                        new Defect("MAJOR", "Nearside front tyre tread depth below requirements", false),
                        new Defect("DANGEROUS", "Offside front brake pipe excessively corroded", true),
                        new Defect("MINOR", "Rear registration plate lamp inoperative", false)
                )
        );

        Vehicle vehicle = new Vehicle(
                "DEMO123",                   // registration
                "FORD",                      // make
                "FOCUS",                     // model
                "BLUE",                      // colour
                "PETROL",                    // fuelType
                1596,                        // engineSizeCc
                LocalDate.of(2018, 6, 1),    // firstUsedDate
                LocalDate.of(2018, 6, 1),    // registrationDate
                LocalDate.of(2018, 5, 15),   // manufactureDate
                null,                        // motTestDueDate
                "No",                        // hasOutstandingRecall
                List.of(passed, failed)      // motTests
        );
        return vehicle;
    }
}
