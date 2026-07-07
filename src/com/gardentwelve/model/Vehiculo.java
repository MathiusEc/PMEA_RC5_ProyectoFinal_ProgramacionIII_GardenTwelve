package com.gardentwelve.model;

import com.gardentwelve.model.util.DateUtils;
import java.time.LocalDateTime;

public class Vehiculo {
    private String placa;
    private String tipo;
    private String modelo;
    private double kilometraje;
    private LocalDateTime fechaMantenimiento;
    private EstadoVehiculo estado;

    public Vehiculo() {}

    public Vehiculo(String placa, String tipo, String modelo) {
        this.placa = placa;
        this.tipo = tipo;
        this.modelo = modelo;
        this.kilometraje = 0.0;
        this.fechaMantenimiento = DateUtils.getCurrentDateTime();
        this.estado = EstadoVehiculo.ACTIVO;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getKilometraje() { return kilometraje; }
    public void setKilometraje(double kilometraje) { this.kilometraje = kilometraje; }

    public LocalDateTime getFechaMantenimiento() { return fechaMantenimiento; }
    public void setFechaMantenimiento(LocalDateTime fechaMantenimiento) { this.fechaMantenimiento = fechaMantenimiento; }

    public EstadoVehiculo getEstado() { return estado; }
    public void setEstado(EstadoVehiculo estado) { this.estado = estado; }
}
