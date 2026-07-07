package com.gardentwelve.controller;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Envio;

import javax.swing.Timer;
import java.util.List;
import java.util.Random;

public class TrackingSimulator {

    private final TrackingTarget target;
    private final AppModel model;
    private Timer timer;

    private int currentState = 0;
    private double progress = 0.0;
    private int speed = 0;
    private String traffic = "Esperando";

    private final int TIMER_DELAY = 100;
    private int ticks = 0;

    // Parámetros variables por envío
    private int baseSpeed = 45;
    private double errorAt = 0.4;
    private double advanceRate = 0.005;
    private boolean simulateError = true;

    public TrackingSimulator(TrackingTarget target, AppModel model) {
        this.target = target;
        this.model = model;
    }

    public void startSimulation() {
        List<Envio> envios = model.getCola().listarTodos();
        if (!envios.isEmpty()) {
            simulateEnvio(envios.get(0));
        } else {
            resetSimulation();
            timer.start();
        }
    }

    public void simulateEnvio(Envio envio) {
        // Generar parámetros únicos basados en el código de guía
        int seed = Math.abs(envio.getCodigoGuia().hashCode());
        Random rng = new Random(seed);

        baseSpeed = 30 + rng.nextInt(30); // 30-60 km/h
        errorAt = 0.3 + (rng.nextDouble() * 0.4); // 0.3-0.7
        advanceRate = 0.003 + (rng.nextDouble() * 0.005); // 0.003-0.008
        simulateError = rng.nextDouble() > 0.3; // 70% de probabilidad de error

        resetSimulation();
        timer.start();
    }

    private void resetSimulation() {
        if (timer != null) {
            timer.stop();
        }
        currentState = 1;
        progress = 0.0;
        speed = baseSpeed;
        traffic = "Despejado";
        ticks = 0;

        target.updateProgress(0.0);
        target.updateTelemetry(speed, traffic);
        target.updateState(1);
        target.hideError();
    }

    public void start() {
        timer = new Timer(TIMER_DELAY, e -> {
            ticks++;

            if (currentState == 0 && ticks > 30) {
                currentState = 1;
                speed = baseSpeed;
                traffic = "Despejado";
                target.updateState(1);
            } else if (currentState == 1) {
                progress += advanceRate;

                // Simular error de conexión
                if (simulateError && progress > errorAt && progress < errorAt + 0.05 && ticks % 100 == 0) {
                    currentState = 3;
                    target.showError();
                    timer.stop();
                    return;
                }

                if (progress >= 1.0) {
                    progress = 1.0;
                    currentState = 2;
                    speed = 0;
                    traffic = "Entregado";
                    target.updateState(2);
                }

                // Variar velocidad ligeramente
                int speedVariation = speed + (int) (Math.random() * 5 - 2);
                target.updateTelemetry(Math.max(0, speedVariation), traffic);
                target.updateProgress(progress);
            } else if (currentState == 2) {
                target.updateProgress(1.0);
                target.updateTelemetry(0, "Entregado");
                timer.stop();
            }
        });
    }

    public void retryConnection() {
        if (currentState == 3) {
            currentState = 1;
            progress = errorAt + 0.1;
            target.hideError();
            if (timer != null) {
                timer.start();
            }
        }
    }

    public void stop() {
        if (timer != null) {
            timer.stop();
        }
    }
}
