package com.gardentwelve.model;

public enum EstadoRepartidor {
    ACTIVO("Activo"),
    SUSPENDIDO("Suspendido"),
    INACTIVO("Inactivo");

    private final String descripcion;

    EstadoRepartidor(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
