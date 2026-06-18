package com.gardentwelve.model;

import com.gardentwelve.model.util.DateUtils;
import java.time.LocalDateTime;
import java.util.Objects;

public class IntentoFallido {
    /** Attribute declaration */
    private String codigoGuia;
    private String motivo;
    private LocalDateTime fecha;
    private String notas;

    /** Constructors & Destructors */
    public IntentoFallido() {
        this.fecha = DateUtils.getCurrentDateTime();
    }

    public IntentoFallido(String codigoGuia, String motivo, String notas) {
        this.codigoGuia = codigoGuia;
        this.motivo = motivo;
        this.notas = notas;
        this.fecha = DateUtils.getCurrentDateTime();
    }

    /** Getters & Setters */
    public String getCodigoGuia() {
        return codigoGuia;
    }

    public void setCodigoGuia(String codigoGuia) {
        this.codigoGuia = codigoGuia;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    @Override
    public String toString() {
        return "IntentoFallido{" + codigoGuia + ", " + motivo + ", " + DateUtils.format(fecha) + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof IntentoFallido that)) return false;
        return Objects.equals(codigoGuia, that.codigoGuia) && Objects.equals(fecha, that.fecha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoGuia, fecha);
    }
}

