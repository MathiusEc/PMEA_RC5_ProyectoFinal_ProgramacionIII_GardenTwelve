package com.gardentwelve.model;

import com.gardentwelve.util.DateUtils;

public class IntentoFallido {
    /** Attribute declaration */
    private String codigoGuia;
    private String motivo;
    private String fecha;   // Format: yyyy-MM-dd HH:mm:ss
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

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

}
