package com.gardentwelve.model;

import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.model.util.Validator;
import java.time.LocalDateTime;
import java.util.Objects;

public class Envio {
    /** Attribute declaration */
    private String codigoGuia;
    private Cliente cliente;
    private Repartidor repartidor;
    private Paquete paquete;
    private EstadoEnvio estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaEntrega;
    private String destino;
    private String parroquiaDestino;
    private String referenciaDestino;
    private double peso;
    private double distancia = 15.0;
    private int tiempoEstimado = 30;
    private static int contadorGuias = 1000;
    private static java.util.function.Consumer<Envio> onEstadoCambiadoListener;

    public static void setContadorGuias(int valor) {
        contadorGuias = valor;
    }

    public static void setOnEstadoCambiadoListener(java.util.function.Consumer<Envio> listener) {
        onEstadoCambiadoListener = listener;
    }

    /** Constructors & Destructors */
    public Envio() {
        this.codigoGuia = "GT-" + contadorGuias++;
        this.estado = EstadoEnvio.REGISTRADO;
        this.fechaCreacion = DateUtils.getCurrentDateTime();
    }

    public Envio(Cliente cliente, String destino, double peso) {
        this.codigoGuia = "GT-" + contadorGuias++;
        this.cliente = cliente;
        this.destino = destino;
        this.parroquiaDestino = "";
        this.referenciaDestino = "";
        this.peso = peso;
        this.estado = EstadoEnvio.REGISTRADO;
        this.fechaCreacion = DateUtils.getCurrentDateTime();
    }

    public Envio(Cliente cliente, Paquete paquete, String destino) {
        this.codigoGuia = "GT-" + contadorGuias++;
        this.cliente = cliente;
        this.paquete = paquete;
        this.destino = destino;
        this.parroquiaDestino = "";
        this.referenciaDestino = "";
        if (paquete != null) {
            this.peso = paquete.getPeso();
        }
        this.estado = EstadoEnvio.REGISTRADO;
        this.fechaCreacion = DateUtils.getCurrentDateTime();
    }

    public Envio(Cliente cliente, String destino, String parroquiaDestino, String referenciaDestino, double peso) {
        this.codigoGuia = "GT-" + contadorGuias++;
        this.cliente = cliente;
        this.destino = destino;
        this.parroquiaDestino = parroquiaDestino;
        this.referenciaDestino = referenciaDestino;
        this.peso = peso;
        this.estado = EstadoEnvio.REGISTRADO;
        this.fechaCreacion = DateUtils.getCurrentDateTime();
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

    public Paquete getPaquete() {
        return paquete;
    }

    public void setPaquete(Paquete paquete) {
        this.paquete = paquete;
    }

    public EstadoEnvio getEstado() {
        return estado;
    }

    public void setEstado(EstadoEnvio estado) {
        this.estado = estado;
        if (onEstadoCambiadoListener != null) {
            onEstadoCambiadoListener.accept(this);
        }
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDateTime fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getParroquiaDestino() {
        return parroquiaDestino;
    }

    public void setParroquiaDestino(String parroquiaDestino) {
        this.parroquiaDestino = parroquiaDestino;
    }

    public String getReferenciaDestino() {
        return referenciaDestino;
    }

    public void setReferenciaDestino(String referenciaDestino) {
        this.referenciaDestino = referenciaDestino;
    }

    public String getDestinoCompleto() {
        StringBuilder sb = new StringBuilder(destino);
        if (parroquiaDestino != null && !parroquiaDestino.isEmpty()) {
            sb.append(" - ").append(parroquiaDestino);
        }
        if (referenciaDestino != null && !referenciaDestino.isEmpty()) {
            sb.append(" (").append(referenciaDestino).append(")");
        }
        return sb.toString();
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public int getTiempoEstimado() {
        return tiempoEstimado;
    }

    public void setTiempoEstimado(int tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }

    @Override
    public String toString() {
        return "Envio{" + codigoGuia + ", " + destino + ", " + estado + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Envio envio)) return false;
        return Objects.equals(codigoGuia, envio.codigoGuia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoGuia);
    }

    public void validar() {
        Validator.validarPeso(peso);
    }
}

