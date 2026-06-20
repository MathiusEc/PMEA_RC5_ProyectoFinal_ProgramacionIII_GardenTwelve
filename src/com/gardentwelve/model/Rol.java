package com.gardentwelve.model;

public enum Rol {
    ADMIN("Administrador"),
    CLIENTE("Cliente"),
    REPARTIDOR("Repartidor");

    private final String descripcion;

    Rol(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
