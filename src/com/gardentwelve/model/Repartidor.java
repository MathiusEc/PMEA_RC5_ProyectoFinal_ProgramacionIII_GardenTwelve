package com.gardentwelve.model;

import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.model.util.Validator;
import java.time.LocalDateTime;
import java.util.Objects;

public class Repartidor {
    /** Attribute declaration */
    private String cedula;
    private String nombre;
    private String apellido;
    private String licencia;
    private EstadoRepartidor estado;
    private LocalDateTime ultimaActualizacion;
    private Vehiculo vehiculoAsignado;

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

    public LocalDateTime getUltimaActualizacion() {
        return ultimaActualizacion;
    }

    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) {
        this.ultimaActualizacion = ultimaActualizacion;
    }

    public Vehiculo getVehiculoAsignado() {
        return vehiculoAsignado;
    }

    public void setVehiculoAsignado(Vehiculo vehiculoAsignado) {
        this.vehiculoAsignado = vehiculoAsignado;
    }

    @Override
    public String toString() {
        return "Repartidor{" + cedula + ", " + nombre + " " + apellido + ", " + estado + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Repartidor that)) return false;
        return Objects.equals(cedula, that.cedula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cedula);
    }

    public void validar() {
        Validator.validarCedula(cedula);
    }
}

