package com.gardentwelve.model;

public class Paquete {
    /** Attribute declaration */
    private String codigoGuia;
    private String descripcion;
    private double peso;
    private String tipoManejo;    // "Frágil", "Prioridad", "Normal"
    private String fechaRegistro; // Format: yyyy-MM-dd HH:mm:ss

    /** Constructors & Destructors */
    public Paquete() {
        this.fechaRegistro = getCurrentDateTime();
    }

    public Paquete(String codigoGuia, String descripcion, double peso, String tipoManejo) {
        this.codigoGuia = codigoGuia;
        this.descripcion = descripcion;
        this.peso = peso;
        this.tipoManejo = tipoManejo;
        this.fechaRegistro = getCurrentDateTime();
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

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    /** Specific Methods of Paquete class */
    private String getCurrentDateTime() {
        return java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
    }
}
