package com.finology.carosell.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.finology.carosell.dto.CreateCarRequest;
import com.finology.carosell.model.Car;
import com.finology.carosell.model.CarType;
import com.finology.carosell.service.CarService;

/**
 * API Controller for managing cars.
 *
 */
@RestController
@RequestMapping("api/v1/cars")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    /**
     * Creates a new car based on the provided type.
     *
     * @param request The DTO containing the CarType.
     * @return The saved Car entity.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Car createCar(@RequestBody CreateCarRequest request) {
        return carService.createCar(request.getType());
    }

    /**
     * Retrieves a list of all cars, or filters by type if provided.
     * GET /api/v1/cars
     * GET /api/v1/cars?type=SPORT
     *
     * @param type The CarType to filter by (optional).
     * @return A list of cars.
     */
    @GetMapping
    public List<Car> getCars(@RequestParam(required = false) CarType type) {
        return carService.findCars(type);
    }

    /**
     * Retrieves a single car by its ID.
     * GET /api/v1/cars/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Car> getCarById(@PathVariable Long id) {
        Car car = carService.findCarById(id);
        if (car != null) {
            // 200 with the car
            return ResponseEntity.ok(car);
        } else {
            // 404 Not Found
            return ResponseEntity.notFound().build();
        }
    }

}
