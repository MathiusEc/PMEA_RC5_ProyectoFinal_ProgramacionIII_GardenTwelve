package com.gardentwelve.controller;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Envio;

import javax.swing.Timer;

public class TrackingSimulator {

    private static final int VELOCIDAD_PROMEDIO_KPH = 30;
    private static final double KM_POR_MINUTO = VELOCIDAD_PROMEDIO_KPH / 60.0;
    private static final int TIMER_DELAY = 100;

    private final TrackingTarget target;
    private final AppModel model;
    private Timer timer;

    private double progress = 0.0;
    private int ticks = 0;
    private double distanciaTotalKm;
    private double advanceRate;

    public TrackingSimulator(TrackingTarget target, AppModel model) {
        this.target = target;
        this.model = model;
    }

    public void startSimulation() {
        java.util.List<Envio> envios = model.getCola().listarTodos();
        if (!envios.isEmpty()) {
            simulateEnvio(envios.get(0));
        } else {
            resetSimulation();
            timer.start();
        }
    }

    public void simulateEnvio(Envio envio) {
        String parroquia = envio.getParroquiaDestino();
        if (parroquia == null || parroquia.isEmpty()) {
            resetSimulation();
            timer.start();
            return;
        }

        Dijkstra.ResultadoDijkstra resultado = Dijkstra.calcularDesdeInaquito(
                model.getGrafoParroquias(), parroquia);

        if (resultado.isEncontrado() && resultado.getDistanciaTotalMinutos() > 0) {
            distanciaTotalKm = resultado.getDistanciaTotalMinutos() * KM_POR_MINUTO;
            double tiempoEstimadoSeg = (distanciaTotalKm / VELOCIDAD_PROMEDIO_KPH) * 3600;
            advanceRate = TIMER_DELAY / tiempoEstimadoSeg;
        } else {
            distanciaTotalKm = 5.0;
            advanceRate = 0.003;
        }

        resetSimulation();
        timer.start();
    }

    private void resetSimulation() {
        if (timer != null) {
            timer.stop();
        }
        progress = 0.0;
        ticks = 0;

        target.updateProgress(0.0);
        target.updateTelemetry(0, "Esperando");
        target.updateState(0);
        target.hideError();
    }

    public void start() {
        timer = new Timer(TIMER_DELAY, e -> {
            ticks++;

            if (ticks <= 30) {
                if (ticks == 1) {
                    target.updateState(1);
                }
                int speed = ticks > 10 ? VELOCIDAD_PROMEDIO_KPH : 0;
                double distanciaRestante = distanciaTotalKm * (1.0 - progress);
                int tiempoRestante = (int) (distanciaRestante / KM_POR_MINUTO);
                target.updateTelemetry(speed, "Despejado");
                target.updateProgress(progress);
                return;
            }

            progress += advanceRate;

            if (progress >= 1.0) {
                progress = 1.0;
                target.updateProgress(1.0);
                target.updateTelemetry(0, "Entregado");
                target.updateState(2);
                timer.stop();
                return;
            }

            int speed = VELOCIDAD_PROMEDIO_KPH + (int) (Math.random() * 6 - 3);
            if (speed < 20) speed = 20;
            double distanciaRestante = distanciaTotalKm * (1.0 - progress);
            int tiempoRestante = (int) (distanciaRestante / KM_POR_MINUTO);
            target.updateTelemetry(speed, "Despejado");
            target.updateProgress(progress);
        });
    }

    public void retryConnection() {
        if (timer != null && !timer.isRunning()) {
            target.hideError();
            timer.start();
        }
    }

    public void stop() {
        if (timer != null) {
            timer.stop();
        }
    }
}
