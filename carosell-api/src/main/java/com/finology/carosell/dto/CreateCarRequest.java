package com.finology.carosell.dto;

import com.finology.carosell.model.CarType;

public class CreateCarRequest {
    private CarType type;

    public CarType getType() {
        return type;
    }

    public void setType(CarType type) {
        this.type = type;
    }
}
