package com.finology.carosell.service;

import org.springframework.stereotype.Service;

import com.finology.carosell.factory.CarFactory;
import com.finology.carosell.model.Car;
import com.finology.carosell.model.CarType;
import com.finology.carosell.repository.CarRepository;

/**
 * Service layer for managing cars.
 * This class orchestrates the factory (TDD #1) and the repository (TDD #2).
 */
@Service
public class CarService {
    private final CarFactory carFactory;
    private final CarRepository carRepository;

    // Constructor injection for dependencies
    public CarService(CarFactory carFactory, CarRepository carRepository) {
        this.carFactory = carFactory;
        this.carRepository = carRepository;
    }

    public Car createCar(CarType type) {
        return null;
    }

}
