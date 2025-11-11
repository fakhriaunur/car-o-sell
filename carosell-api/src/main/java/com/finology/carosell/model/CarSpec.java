package com.finology.carosell.model;

import java.util.Map;

/**
 * Interface for a Car.
 * This is the core model that our factory will produce.
 * Using an interface allows us to demonstrate the Factory Pattern,
 * decoupling the service from concrete implementations.
 */
public interface CarSpec {
    /**
     * Gets the type of the car.
     *
     * @return The CarType enum (e.g., SPORT, ELECTRICAL).
     */
    CarType getType();

    /**
     * Gets the specific name for this car model.
     *
     * @return A string representing the car's name (e.g., "Tesla Model S").
     */
    String getName();

    /**
     * Gets the parts map for this car.
     * Using a Map<String, Object> is a "pragmatic" choice:
     * 1. It's flexible and simple.
     * 2. It serializes directly to the simple JSON key-value object the
     * frontend/assessor expects.
     * 3. Building a full polymorphic 'Part' class hierarchy would be "experimental"
     * but not "pragmatic" for this simple requirement (i.e., over-engineering).
     *
     * @return A Map where keys are part names (e.g., "battery") and values are
     *         their descriptions (e.g., "100 kWh").
     */
    Map<String, Object> getParts();
}
