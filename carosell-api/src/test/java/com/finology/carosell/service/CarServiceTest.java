package com.finology.carosell.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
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

    private CarSpec sportSpec; // example of sportCar implementattion
    private Car carEntity;
    private Car savedCarEntity;

    @BeforeEach
    void setUp() {
        sportSpec = new SportCar();

        Map<String, String> entityParts = sportSpec.getParts().entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> String.valueOf(entry.getValue())));

        carEntity = new Car(
                sportSpec.getType(),
                sportSpec.getName(),
                entityParts);

        savedCarEntity = new Car(
                sportSpec.getType(),
                sportSpec.getName(),
                entityParts);
        savedCarEntity.setId(1L);
    }

    @Test
    @DisplayName("Service should create a car, then save it, and then return the saved car")
    void createCar_shouldReturnSavedCar() {
        // --- Arrange (Given) ---
        when(carFactory.createCar(CarType.SPORT)).thenReturn(sportSpec);
        when(carRepository.save(any(Car.class))).thenReturn(savedCarEntity);

        // --- Act (When) ---
        Car result = carService.createCar(CarType.SPORT);

        // --- Assert (Then) ---
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Firebolt GT");
    }

    @Test
    @DisplayName("Service find cars with NULL type and then should return all")
    void findCars_withNullType_shouldReturnAll() {
        // Arrange
        when(carRepository.findAll()).thenReturn(List.of(savedCarEntity));

        // Act
        List<Car> results = carService.findCars(null);

        // Assert
        assertThat(results).isNotNull();
        assertThat(results).hasSize(1);
        verify(carRepository).findAll();
    }

    @Test
    @DisplayName("Service find cars with a type and then should return a filtered list")
    void findCars_withType_shouldReturnFilteredList() {
        // Arrange
        when(carRepository.findByType(CarType.SPORT)).thenReturn(List.of(savedCarEntity));

        // Act
        List<Car> results = carService.findCars(CarType.SPORT);

        // Assert
        assertThat(results).isNotNull();
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getName()).isEqualTo("Firebolt GT");
        verify(carRepository).findByType(CarType.SPORT);
    }

    @Test
    @DisplayName("Service should find a car by ID and then return the car")
    void findCarById_shouldReturnCar() {
        // Arrange
        when(carRepository.findById(1L)).thenReturn(Optional.of(savedCarEntity));

        // Act
        Car result = carService.findCarById(1L);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    @DisplayName("Service should find a car by ID but should throw exception when not found")
    void findCarById_shouldThrowException_whenNotFound() {
        // Arrange
        when(carRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Car result = carService.findCarById(99L);

        // Assert
        assertThat(result).isNull();
    }

}
