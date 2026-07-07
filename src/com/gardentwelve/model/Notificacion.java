package com.gardentwelve.model;

import java.time.LocalDateTime;

public class Notificacion {
    private String codigoGuia;
    private String clienteCedula;
    private String mensaje;
    private LocalDateTime fecha;
    private boolean leido;

    public Notificacion() {
        this.leido = false;
    }

    public Notificacion(String codigoGuia, String clienteCedula, String mensaje, LocalDateTime fecha) {
        this.codigoGuia = codigoGuia;
        this.clienteCedula = clienteCedula;
        this.mensaje = mensaje;
        this.fecha = fecha;
        this.leido = false;
    }

    public String getCodigoGuia() {
        return codigoGuia;
    }

    public void setCodigoGuia(String codigoGuia) {
        this.codigoGuia = codigoGuia;
    }

    public String getClienteCedula() {
        return clienteCedula;
    }

    public void setClienteCedula(String clienteCedula) {
        this.clienteCedula = clienteCedula;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public boolean isLeido() {
        return leido;
    }

    public void setLeido(boolean leido) {
        this.leido = leido;
    }
}
