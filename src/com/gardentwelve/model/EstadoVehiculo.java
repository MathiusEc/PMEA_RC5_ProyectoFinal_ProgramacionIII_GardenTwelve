package com.gardentwelve.model;

public enum EstadoVehiculo {
    ACTIVO("Activo"),
    INACTIVO("Inactivo"),
    EN_TALLER("En Taller");

    private final String display;

    EstadoVehiculo(String display) {
        this.display = display;
    }

    @Override
    public String toString() {
        return display;
    }
}
