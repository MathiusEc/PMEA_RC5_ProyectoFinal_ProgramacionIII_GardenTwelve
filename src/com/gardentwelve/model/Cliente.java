package com.gardentwelve.model;

import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.model.util.Validator;
import java.time.LocalDateTime;
import java.util.Objects;

public class Cliente {
    /** Attribute declaration */
    private String cedula;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private LocalDateTime fechaRegistro;

    /** Constructors & Destructors */
    public Cliente() {
        this.fechaRegistro = DateUtils.getCurrentDateTime();
    }

    public Cliente(String cedula, String nombre, String apellido, String email, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.fechaRegistro = DateUtils.getCurrentDateTime();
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Cliente{" + cedula + ", " + nombre + " " + apellido + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente cliente)) return false;
        return Objects.equals(cedula, cliente.cedula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cedula);
    }

    public void validar() {
        Validator.validarCedula(cedula);
        Validator.validarEmail(email);
    }
}

