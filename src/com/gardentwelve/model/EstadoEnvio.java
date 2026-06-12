package com.gardentwelve.model;

public enum EstadoEnvio {
    REGISTRADO("Registrado"),
    EN_DESPACHO("En despacho"),
    EN_RUTA("En ruta"),
    EN_DESTINO("En destino"),
    ENTREGADO("Entregado"),
    FALLIDO("Fallido");

    /** Attribute declaration */
    private final String descripcion;

    /** Constructors & Destructors */
    EstadoEnvio(String descripcion) {
        this.descripcion = descripcion;
    }

    /** Getters & Setters */
    public String getDescripcion() {
        return descripcion;
    }
}
