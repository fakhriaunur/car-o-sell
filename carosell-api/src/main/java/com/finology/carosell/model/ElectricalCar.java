package com.finology.carosell.model;

import java.util.Map;

public class ElectricalCar implements CarSpec {

    @Override
    public String getName() {
        return "Tesla Model S";
    }

    @Override
    public Map<String, Object> getParts() {
        return Map.of(
                "battery", "100 kWh Long Range",
                "motor", "Dual Motor AWD",
                "infotainment", "17-inch Cinematic Display");
    }

    @Override
    public CarType getType() {
        return CarType.ELECTRICAL;
    }
}
