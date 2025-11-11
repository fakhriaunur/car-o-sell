package com.finology.carosell.controller;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Map;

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

@WebMvcTest(CarController.class)
class CarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CarService carService;

    @Test
    void createCar_shouldReturn201Created_andTheCreatedCar() throws Exception {
        // --- Arrange ---
        CreateCarRequest request = new CreateCarRequest();
        request.setType(CarType.SPORT);
        String requestJson = objectMapper.writeValueAsString(request);

        Car savedCar = new Car(
                CarType.SPORT,
                "Firebolt GT",
                Map.of("engine", "5.2L V10"));
        savedCar.setId(1L);

        when(carService.createCar(CarType.SPORT)).thenReturn(savedCar);

        // --- Act & Assert ---
        mockMvc.perform(post("/api/v1/cars")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Firebolt GT"));
    }

    // --- NEW "RED" TEST 1 ---
    @Test
    void getCars_withNoParam_shouldReturnAllCars() throws Exception {
        // --- Arrange ---
        Car car1 = new Car(CarType.SPORT, "Firebolt GT", Map.of("engine", "5.2L V10"));
        car1.setId(1L);
        Car car2 = new Car(CarType.ELECTRICAL, "Tesla Model S", Map.of("battery", "100 kWh"));
        car2.setId(2L);

        when(carService.findCars(null)).thenReturn(List.of(car1, car2));

        // --- Act & Assert ---
        mockMvc.perform(get("/api/v1/cars"))
                .andExpect(status().isOk()) // Expect 200 OK
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name", is("Firebolt GT")))
                .andExpect(jsonPath("$[1].name", is("Tesla Model S")));

        verify(carService).findCars(null);
    }

    @Test
    void getCars_withTypeParam_shouldReturnFilteredCars() throws Exception {
        // --- Arrange ---
        Car car1 = new Car(CarType.SPORT, "Firebolt GT", Map.of("engine", "5.2L V10"));
        car1.setId(1L);

        when(carService.findCars(CarType.SPORT)).thenReturn(List.of(car1));

        // --- Act & Assert ---
        mockMvc.perform(get("/api/v1/cars")
                .param("type", "SPORT"))
                .andExpect(status().isOk()) // Expect 200 OK
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name", is("Firebolt GT")));

        verify(carService).findCars(CarType.SPORT);
    }

    // --- NEW "RED" TEST 2 ---
    @Test
    void getCarById_shouldReturn200OK_andSingleCar() throws Exception {
        // --- Arrange ---
        Car car1 = new Car(CarType.SPORT, "Firebolt GT", Map.of("engine", "5.2L V10"));
        car1.setId(1L);

        when(carService.findCarById(1L)).thenReturn(car1);

        // --- Act & Assert ---
        mockMvc.perform(get("/api/v1/cars/1"))
                .andExpect(status().isOk()) // Expect 200 OK
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.name", is("Firebolt GT")));
    }

    // --- NEW "RED" TEST 3 (Exception case) ---
    @Test
    void getCarById_shouldReturn404_whenCarNotFound() throws Exception {
        // --- Arrange ---
        when(carService.findCarById(99L)).thenReturn(null);

        // --- Act & Assert ---
        mockMvc.perform(get("/api/v1/cars/99"))
                .andExpect(status().isNotFound()); // Expect 404 Not Found
    }
}
