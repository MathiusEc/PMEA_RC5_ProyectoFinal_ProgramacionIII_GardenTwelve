package com.gardentwelve.model;

public class Envio {
    /** Attribute declaration */
    private String codigoGuia;
    private Cliente cliente;
    private Repartidor repartidor;
    private EstadoEnvio estado;
    private String fechaCreacion;    // Format: yyyy-MM-dd HH:mm:ss
    private String fechaEntrega;     // Format: yyyy-MM-dd HH:mm:ss
    private String destino;
    private double peso;
    private static int contadorGuias = 1000;

    /** Constructors & Destructors */
    public Envio() {
        this.codigoGuia = "GT-" + contadorGuias++;
        this.estado = EstadoEnvio.REGISTRADO;
        this.fechaCreacion = getCurrentDateTime();
    }

    public Envio(Cliente cliente, String destino, double peso) {
        this.codigoGuia = "GT-" + contadorGuias++;
        this.cliente = cliente;
        this.destino = destino;
        this.peso = peso;
        this.estado = EstadoEnvio.REGISTRADO;
        this.fechaCreacion = getCurrentDateTime();
    }

    /** Getters & Setters */
    public String getCodigoGuia() {
        return codigoGuia;
    }

    public void setCodigoGuia(String codigoGuia) {
        this.codigoGuia = codigoGuia;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    public void setRepartidor(Repartidor repartidor) {
        this.repartidor = repartidor;
    }

    public EstadoEnvio getEstado() {
        return estado;
    }

    public void setEstado(EstadoEnvio estado) {
        this.estado = estado;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    /** Specific Methods of Envio class */
    private String getCurrentDateTime() {
        return java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
    }
}
