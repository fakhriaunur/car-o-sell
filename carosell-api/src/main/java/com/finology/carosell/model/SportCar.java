package com.finology.carosell.model;

import java.util.Map;

public class SportCar implements CarSpec {

    @Override
    public CarType getType() {
        return CarType.SPORT;
    }

    @Override
    public String getName() {
        return "Firebolt GT";
    }

    @Override
    public Map<String, Object> getParts() {
        return Map.of(
                "engine", "5.2L V10",
                "spoiler", "Carbon Fiber Wing",
                "turbo", "Twin-Scroll");
    }

}
