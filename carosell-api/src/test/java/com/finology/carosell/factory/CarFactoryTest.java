package com.finology.carosell.factory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.finology.carosell.model.CarSpec;
import com.finology.carosell.model.CarType;
import com.finology.carosell.model.ElectricalCar;
import com.finology.carosell.model.SportCar;
import com.finology.carosell.model.TwoWheelerCar;

/**
 * TDD Test Case for the CarFactory.
 *
 * This test class follows the "Red-Green-Refactor" cycle.
 *
 * This test directly proves the "Thinking process and logic"
 * and "Software Design" requirements.
 */
@SpringBootTest
class CarFactoryTest {

    @Autowired
    private CarFactory carFactory;

    @Test
    @DisplayName("Factory should create a valid SportCar instance for SPORT type")
    void whenCreateSportCar_shouldReturnSportCarInstance() {
        CarSpec car = carFactory.createCar(CarType.SPORT);

        assertNotNull(car, "Car should not be null");
        assertTrue(car instanceof SportCar, "Car should be an instance of SportCar");
        assertEquals(CarType.SPORT, car.getType(), "Car type should be SPORT");
    }

    @Test
    @DisplayName("Factory should create a valid ElectricalCar instance for ELECTRICAL type")
    void whenCreateElectricalCar_shouldReturnElectricalCarInstance() {
        CarSpec car = carFactory.createCar(CarType.ELECTRICAL);

        assertNotNull(car, "Car should not be null");
        assertTrue(car instanceof ElectricalCar, "Car should be an instance of ElectricalCar");
        assertEquals(CarType.ELECTRICAL, car.getType(), "Car type should be ELECTRICAL");
    }

    @Test
    @DisplayName("Factory should create a valid TwoWheelerCar instance for TWOWHEELER type")
    void whenCreateTwoWheelerCar_shouldReturnTwoWheelerCarInstance() {
        CarSpec car = carFactory.createCar(CarType.TWO_WHEELER);

        assertNotNull(car, "Car should not be null");
        assertTrue(car instanceof TwoWheelerCar, "Car should be an instance of TwoWheelerCar");
        assertEquals(CarType.TWO_WHEELER, car.getType(), "Car type should be TWOWHEELER");
    }

    @Test
    @DisplayName("Factory should throw exception for a null car type")
    void whenCreateCarWithNullType_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            carFactory.createCar(null);
        }, "Factory should throw IllegalArgumentException for null type");
    }

}
