package com.finology.carosell.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finology.carosell.dto.CreateCarRequest;
import com.finology.carosell.model.Car;
import com.finology.carosell.model.CarType;
import com.finology.carosell.service.CarService;

/**
 * TDD Test Case for the CarController (TDD Cycle #3).
 *
 * @WebMvcTest(CarController.class) tells Spring Boot to *only* test the
 *                                  CarController. It does not load the full
 *                                  application context,
 *                                  making it a fast, focused unit test for the
 *                                  web layer.
 */
@WebMvcTest(CarController.class)
class CarControllerTest {

    @Autowired
    private MockMvc mockMvc; // The tool to perform mock HTTP requests

    @Autowired
    private ObjectMapper objectMapper; // Utility to convert objects to JSON

    /**
     * We use @MockitoBean to create a mock of the CarService.
     * The controller (our test subject) will be injected with this
     * mock, not the real service.
     */
    @MockitoBean
    private CarService carService;

    @Test
    @DisplayName("Controller should create a car, return 201 and the created car")
    void createCar_shouldReturn201Created_andTheCreatedCar() throws Exception {
        // --- Arrange (Given) ---

        // 1. Define the DTO request we will send
        CreateCarRequest request = new CreateCarRequest();
        request.setType(CarType.SPORT);
        String requestJson = objectMapper.writeValueAsString(request);

        // 2. Define the Car *Entity* that our *mock* service will return
        Car savedCar = new Car(
                CarType.SPORT,
                "Firebolt GT",
                Map.of("engine", "5.2L V10"));
        savedCar.setId(1L);

        // 3. Configure the mock service
        // "When carService.createCar(SPORT) is called, return our savedCar"
        when(carService.createCar(CarType.SPORT)).thenReturn(savedCar);

        // --- Act & Assert (When & Then) ---
        // Perform the POST request and assert the results
        mockMvc.perform(post("/api/v1/cars")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isCreated()) // We expect 201
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Firebolt GT"));
    }
}
