package com.finology.carosell.model;

import java.util.Map;

/**
 * Concrete implementation for a 2-Wheeler (Motorcycle).
 * The prompt used "2 wheels" and "car" interchangeably, so we treat it
 * as another vehicle type the factory can produce.
 */
public class TwoWheelerCar implements CarSpec {

    @Override
    public CarType getType() {
        return CarType.TWO_WHEELER;
    }

    @Override
    public String getName() {
        return "Velocity Raptor";
    }

    @Override
    public Map<String, Object> getParts() {
        return Map.of(
                "engine", "1000cc V-Twin",
                "exhaust", "Akrapovic Full System",
                "drive", "Chain Drive");
    }

}
