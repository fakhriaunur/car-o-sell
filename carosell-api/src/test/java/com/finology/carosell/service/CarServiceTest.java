package com.finology.carosell.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.finology.carosell.factory.CarFactory;
import com.finology.carosell.model.Car;
import com.finology.carosell.model.CarSpec;
import com.finology.carosell.model.CarType;
import com.finology.carosell.model.SportCar;
import com.finology.carosell.repository.CarRepository;

/**
 * Test class for the CarService.
 * This is TDD Cycle #2.
 */
@ExtendWith(MockitoExtension.class)
class CarServiceTest {

    @Mock
    private CarFactory carFactory; // Mock TDD #1

    @Mock
    private CarRepository carRepository; // Mock our new repository

    @InjectMocks
    private CarService carService; // The real service, with mocks injected

    @Test
    @DisplayName("Service should use factory and repository to create and save a car")
    void createCar_shouldUseFactoryAndRepository_toCreateAndSaveCar() {
        // --- Arrange (Given) ---

        // 1. Define the "blueprint" our mock factory will return
        CarSpec sportSpec = new SportCar(); // Use a real implementation for the spec

        // 2. Define the "saved car" our mock repository will return
        // This is the Car *Entity*
        Car savedCarEntity = new Car(
                CarType.SPORT,
                "Firebolt GT",
                Map.of("engine", "5.2L V10"));
        savedCarEntity.setId(1L); // Simulate it being saved

        // 3. Configure the mocks
        // "When the factory's createCar(SPORT) is called, return our blueprint"
        when(carFactory.createCar(CarType.SPORT)).thenReturn(sportSpec);

        // "When the repository's save(any Car object) is called, return the saved
        // entity"
        when(carRepository.save(any(Car.class))).thenReturn(savedCarEntity);

        // --- Act (When) ---
        // Call the service method, which will return 'null' (from our stub)
        Car result = carService.createCar(CarType.SPORT);

        // --- Assert (Then) ---
        // This assertion will FAIL because 'result' is null.
        // This is our desired "Red" state.
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Firebolt GT");
    }
}
