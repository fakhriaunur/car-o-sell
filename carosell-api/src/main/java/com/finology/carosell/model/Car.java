package com.finology.carosell.model;

import java.util.Map;
import java.util.Objects;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;

/**
 * Represents the database Entity for a Car.
 * This is a concrete POJO class that JpaRepository will manage.
 * The CarService will translate a CarSpec *into* this object for saving.
 */
@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING) // Stores the enum as a string (e.g., "SPORT")
    @Column(nullable = false)
    private CarType type;

    @Column(nullable = false)
    private String name;

    /**
     * Stores the parts as a simple key-value map.
     * We map the DTO's Map<String, Object> to Map<String, String>
     * for pragmatic and simple database storage.
     *
     * @ElementCollection tells JPA to store this in a separate table.
     */
    @ElementCollection
    @CollectionTable(name = "car_parts", joinColumns = @JoinColumn(name = "car_id"))
    @MapKeyColumn(name = "part_key")
    @Column(name = "part_value")
    private Map<String, String> parts;

    // Default constructor required by JPA
    public Car() {
    }

    // Constructor for testing and translation
    public Car(CarType type, String name, Map<String, String> parts) {
        this.type = type;
        this.name = name;
        this.parts = parts;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CarType getType() {
        return type;
    }

    public void setType(CarType type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, String> getParts() {
        return parts;
    }

    public void setParts(Map<String, String> parts) {
        this.parts = parts;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Car car = (Car) o;
        return Objects.equals(id, car.id) && type == car.type && Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, name);
    }
}
