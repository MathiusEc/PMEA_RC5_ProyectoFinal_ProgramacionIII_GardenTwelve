package com.gardentwelve.model;

public class Repartidor {
    /** Attribute declaration */
    private String cedula;
    private String nombre;
    private String apellido;
    private String licencia;
    private String estado;       // "Activo", "Suspendido", "Inactivo"
    private String ultimaActualizacion; // Format: yyyy-MM-dd HH:mm:ss

    /** Constructors & Destructors */
    public Repartidor() {
        this.estado = "Activo";
        this.ultimaActualizacion = getCurrentDateTime();
    }

    public Repartidor(String cedula, String nombre, String apellido, String licencia) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.licencia = licencia;
        this.estado = "Activo";
        this.ultimaActualizacion = getCurrentDateTime();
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getUltimaActualizacion() {
        return ultimaActualizacion;
    }

    public void setUltimaActualizacion(String ultimaActualizacion) {
        this.ultimaActualizacion = ultimaActualizacion;
    }

    /** Specific Methods of Repartidor class */
    private String getCurrentDateTime() {
        return java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
    }
}
