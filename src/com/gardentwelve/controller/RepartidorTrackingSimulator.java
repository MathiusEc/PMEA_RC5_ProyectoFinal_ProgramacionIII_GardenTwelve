package com.gardentwelve.controller;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.Repartidor;

import javax.swing.Timer;
import java.util.List;

public class RepartidorTrackingSimulator {

    private final TrackingTarget target;
    private final AppModel model;
    private final Repartidor repartidor;
    private Timer timer;

    private final int POLL_DELAY = 500;

    public RepartidorTrackingSimulator(TrackingTarget target, AppModel model, Repartidor repartidor) {
        this.target = target;
        this.model = model;
        this.repartidor = repartidor;
    }

    public void start() {
        updateProgress();

        timer = new Timer(POLL_DELAY, e -> {
            updateProgress();

            // Verificar si todos los envíos están entregados
            List<Envio> enviosAsignados = obtenerEnviosAsignados();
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
        List<Envio> enviosAsignados = obtenerEnviosAsignados();

        if (enviosAsignados.isEmpty()) {
            target.updateProgress(0.0);
            target.updateTelemetry(0, "Sin entregas asignadas");
            return;
        }

        double progresoTotal = 0.0;
        int entregasCompletadas = 0;

        for (Envio e : enviosAsignados) {
            EstadoEnvio estado = e.getEstado();
            if (estado == EstadoEnvio.ENTREGADO) {
                progresoTotal += 1.0;
                entregasCompletadas++;
            } else if (estado == EstadoEnvio.EN_DESTINO) {
                progresoTotal += 0.9;
            } else if (estado == EstadoEnvio.EN_RUTA) {
                progresoTotal += 0.6;
            } else if (estado == EstadoEnvio.EN_DESPACHO) {
                progresoTotal += 0.3;
            }
        }

        double progresoPromedio = progresoTotal / enviosAsignados.size();
        target.updateProgress(progresoPromedio);

        String mensaje = String.format("%d/%d entregas completadas", entregasCompletadas, enviosAsignados.size());
        target.updateTelemetry(0, mensaje);
    }

    private List<Envio> obtenerEnviosAsignados() {
        List<Envio> asignados = new java.util.ArrayList<>();
        List<Envio> todosEnvios = model.getCola().listarTodos();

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
