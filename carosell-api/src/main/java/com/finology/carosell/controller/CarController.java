package com.finology.carosell.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.finology.carosell.dto.CreateCarRequest;
import com.finology.carosell.model.Car;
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
}
