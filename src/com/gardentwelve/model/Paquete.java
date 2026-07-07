package com.gardentwelve.model;

import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.model.util.Validator;
import java.time.LocalDateTime;
import java.util.Objects;

public class Paquete {
    /** Attribute declaration */
    private String codigoGuia;
    private String descripcion;
    private double peso;
    private String tipoManejo;    // "Frágil", "Prioridad", "Normal"
    private String urgencia = "Media"; // "Alta", "Media", "Baja"
    private LocalDateTime fechaRegistro;

    /** Constructors & Destructors */
    public Paquete() {
        this.fechaRegistro = DateUtils.getCurrentDateTime();
    }

    public Paquete(String codigoGuia, String descripcion, double peso, String tipoManejo) {
        this.codigoGuia = codigoGuia;
        this.descripcion = descripcion;
        this.peso = peso;
        this.tipoManejo = tipoManejo;
        this.fechaRegistro = DateUtils.getCurrentDateTime();
    }

    /** Getters & Setters */
    public String getCodigoGuia() {
        return codigoGuia;
    }

    public void setCodigoGuia(String codigoGuia) {
        this.codigoGuia = codigoGuia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getTipoManejo() {
        return tipoManejo;
    }

    public void setTipoManejo(String tipoManejo) {
        this.tipoManejo = tipoManejo;
    }

    public String getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(String urgencia) {
        this.urgencia = urgencia;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Paquete{" + codigoGuia + ", " + descripcion + ", " + peso + "kg, Urgencia:" + urgencia + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Paquete paquete)) return false;
        return Objects.equals(codigoGuia, paquete.codigoGuia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoGuia);
    }

    public void validar() {
        Validator.validarPeso(peso);
    }
}

