package com.finology.carosell.factory;

import org.springframework.stereotype.Component;

import com.finology.carosell.model.Car;
import com.finology.carosell.model.CarType;

/**
 * Factory for creating Car objects.
 * This class is the "pragmatic" implementation of the Factory Pattern,
 * decoupling the service layer from the concrete car implementations.
 */
@Component
public class CarFactory {
    public Car createCar(CarType type) {
        throw new UnsupportedOperationException();
    }
}
