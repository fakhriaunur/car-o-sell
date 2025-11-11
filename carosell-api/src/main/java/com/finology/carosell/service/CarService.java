package com.finology.carosell.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.finology.carosell.factory.CarFactory;
import com.finology.carosell.model.Car;
import com.finology.carosell.model.CarSpec;
import com.finology.carosell.model.CarType;
import com.finology.carosell.repository.CarRepository;

import io.micrometer.common.lang.Nullable;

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
        CarSpec spec = carFactory.createCar(type);
        Car carEntity = translateSpecToEntity(spec);

        return carRepository.save(carEntity);
    }

    /**
     * Finds all cars, or filters by type if one is provided.
     *
     * @param type The CarType to filter by (can be null).
     * @return A list of cars.
     */
    public List<Car> findCars(@Nullable CarType type) {
        if (type == null) {
            return carRepository.findAll();
        } else {
            return carRepository.findByType(type);
        }
    }

    public Car findCarById(Long id) {
        // Returns null if not found (matching our test case)
        return carRepository.findById(id).orElse(null);
    }

    /**
     * Private helper method to perform the translation.
     * This is the core logic connecting TDD #1 and TDD #2.
     *
     * It also handles the pragmatic conversion from Map<String, Object>
     * (from CarSpec) to Map<String, String> (for the Car entity)
     * for simple database persistence.
     */
    private Car translateSpecToEntity(CarSpec spec) {
        if (spec == null) {
            return null;
        }

        // Convert Map<String, Object> to Map<String, String>
        // This is a pragmatic choice for simple persistence.
        Map<String, String> entityParts = spec.getParts().entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> String.valueOf(entry.getValue())));

        return new Car(
                spec.getType(),
                spec.getName(),
                entityParts);
    }

}
