package com.gardentwelve.model;

import com.gardentwelve.util.DateUtils;

public class Repartidor {
    /** Attribute declaration */
    private String cedula;
    private String nombre;
    private String apellido;
    private String licencia;
    private EstadoRepartidor estado;
    private String ultimaActualizacion; // Format: yyyy-MM-dd HH:mm:ss

    /** Constructors & Destructors */
    public Repartidor() {
        this.estado = EstadoRepartidor.ACTIVO;
        this.ultimaActualizacion = DateUtils.getCurrentDateTime();
    }

    public Repartidor(String cedula, String nombre, String apellido, String licencia) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.licencia = licencia;
        this.estado = EstadoRepartidor.ACTIVO;
        this.ultimaActualizacion = DateUtils.getCurrentDateTime();
    }

    /** Getters & Setters */
    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    public EstadoRepartidor getEstado() {
        return estado;
    }

    public void setEstado(EstadoRepartidor estado) {
        this.estado = estado;
    }

    public String getUltimaActualizacion() {
        return ultimaActualizacion;
    }

    public void setUltimaActualizacion(String ultimaActualizacion) {
        this.ultimaActualizacion = ultimaActualizacion;
    }

}
