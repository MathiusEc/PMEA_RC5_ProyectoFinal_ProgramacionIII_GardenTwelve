package com.gardentwelve.controller;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.Repartidor;

import javax.swing.Timer;

public class RepartidorTrackingSimulator {

    private static final int VELOCIDAD_PROMEDIO_KPH = 30;
    private static final double KM_POR_MINUTO = VELOCIDAD_PROMEDIO_KPH / 60.0;
    private static final int TIMER_DELAY = 500;

    private final TrackingTarget target;
    private final AppModel model;
    private final Repartidor repartidor;
    private Timer timer;

    public RepartidorTrackingSimulator(TrackingTarget target, AppModel model, Repartidor repartidor) {
        this.target = target;
        this.model = model;
        this.repartidor = repartidor;
    }

    public void start() {
        updateProgress();

        timer = new Timer(TIMER_DELAY, e -> {
            updateProgress();

            java.util.List<Envio> enviosAsignados = obtenerEnviosAsignados();
            boolean todosEntregados = enviosAsignados.stream()
                    .allMatch(envio -> envio.getEstado() == EstadoEnvio.ENTREGADO);

            if (todosEntregados && !enviosAsignados.isEmpty()) {
                target.updateProgress(1.0);
                target.updateTelemetry(0, "Todas las entregas completadas");
                timer.stop();
            }
        });
        timer.start();
    }

    private void updateProgress() {
        java.util.List<Envio> enviosAsignados = obtenerEnviosAsignados();

        if (enviosAsignados.isEmpty()) {
            target.updateProgress(0.0);
            target.updateTelemetry(0, "Sin entregas asignadas");
            return;
        }

        double progresoTotal = 0.0;
        int entregasCompletadas = 0;
        double distanciaTotalKm = 0.0;
        double distanciaRecorridaKm = 0.0;

        for (Envio e : enviosAsignados) {
            double distKm = calcularDistanciaEnvio(e);
            distanciaTotalKm += distKm;

            EstadoEnvio estado = e.getEstado();
            if (estado == EstadoEnvio.ENTREGADO) {
                progresoTotal += 1.0;
                entregasCompletadas++;
                distanciaRecorridaKm += distKm;
            } else if (estado == EstadoEnvio.EN_DESTINO) {
                progresoTotal += 0.9;
                distanciaRecorridaKm += distKm * 0.9;
            } else if (estado == EstadoEnvio.EN_RUTA) {
                progresoTotal += 0.6;
                distanciaRecorridaKm += distKm * 0.6;
            } else if (estado == EstadoEnvio.EN_DESPACHO) {
                progresoTotal += 0.3;
                distanciaRecorridaKm += distKm * 0.3;
            }
        }

        double progresoPromedio = progresoTotal / enviosAsignados.size();
        target.updateProgress(progresoPromedio);

        double distanciaRestanteKm = distanciaTotalKm - distanciaRecorridaKm;
        int tiempoRestante = distanciaRestanteKm > 0 ? (int) (distanciaRestanteKm / KM_POR_MINUTO) : 0;
        String mensaje = String.format("%d/%d entregas | %.1f km restantes | ~%d min",
                entregasCompletadas, enviosAsignados.size(), distanciaRestanteKm, tiempoRestante);
        target.updateTelemetry(VELOCIDAD_PROMEDIO_KPH, mensaje);
    }

    private double calcularDistanciaEnvio(Envio envio) {
        String parroquia = envio.getParroquiaDestino();
        if (parroquia == null || parroquia.isEmpty()) {
            return envio.getDistancia() > 0 ? envio.getDistancia() : 5.0;
        }

        Dijkstra.ResultadoDijkstra resultado = Dijkstra.calcularDesdeInaquito(
                model.getGrafoParroquias(), parroquia);

        if (resultado.isEncontrado() && resultado.getDistanciaTotalMinutos() > 0) {
            return resultado.getDistanciaTotalMinutos() * KM_POR_MINUTO;
        }
        return envio.getDistancia() > 0 ? envio.getDistancia() : 5.0;
    }

    private java.util.List<Envio> obtenerEnviosAsignados() {
        java.util.List<Envio> asignados = new java.util.ArrayList<>();
        java.util.List<Envio> todosEnvios = model.getCola().listarTodos();

        for (Envio e : todosEnvios) {
            if (e.getRepartidor() != null && e.getRepartidor().getCedula().equals(repartidor.getCedula())) {
                asignados.add(e);
            }
        }

        return asignados;
    }

    public void stop() {
        if (timer != null) {
            timer.stop();
        }
    }
}
