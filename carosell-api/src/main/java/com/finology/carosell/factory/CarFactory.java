package com.finology.carosell.factory;

import org.springframework.stereotype.Component;

import com.finology.carosell.model.CarSpec;
import com.finology.carosell.model.CarType;
import com.finology.carosell.model.ElectricalCar;
import com.finology.carosell.model.SportCar;
import com.finology.carosell.model.TwoWheelerCar;

/**
 * Factory for creating Car objects.
 * This class is the "pragmatic" implementation of the Factory Pattern,
 * decoupling the service layer from the concrete car implementations.
 */
@Component
public class CarFactory {
    public CarSpec createCar(CarType type) {
        // "Pragmatic" validation. Our test 'shouldThrowForNullType'
        // forces us to write this. This is TDD in action.
        if (type == null) {
            throw new IllegalArgumentException("Car type cannot be null");
        }

        return switch (type) {
            case ELECTRICAL -> new ElectricalCar();
            case SPORT -> new SportCar();
            case TWO_WHEELER -> new TwoWheelerCar();
            // The default case is not needed because our @EnumSource
            // test guarantees we cover all enum types.
            // If a new enum is added, the 'switch' would be incomplete,
            // but our *test* would fail first, which is the TDD safety net.
        };
    }
}
