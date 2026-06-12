package com.gardentwelve.model;

public class Cliente {
    /** Attribute declaration */
    private String cedula;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String fechaRegistro; // Format: yyyy-MM-dd HH:mm:ss

    /** Constructors & Destructors */
    public Cliente() {
        this.fechaRegistro = getCurrentDateTime();
    }

    public Cliente(String cedula, String nombre, String apellido, String email, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.fechaRegistro = getCurrentDateTime();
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

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    /** Specific Methods of Cliente class */
    private String getCurrentDateTime() {
        return java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
    }
}
