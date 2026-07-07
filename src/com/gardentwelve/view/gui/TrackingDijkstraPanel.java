package com.gardentwelve.view.gui;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.controller.Dijkstra;
import com.gardentwelve.controller.TrackingTarget;
import com.gardentwelve.model.estructuras.NodoParroquia;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.util.List;

public class TrackingDijkstraPanel extends JPanel implements TrackingTarget {

    private final AppModel model;
    private final MapPanel mapPanel;
    private Timer timer;
    private double progress = 0.0;
    private String destinoActual;
    private List<NodoParroquia> rutaActual;
    private int distanciaMinutos;

    private static final int TIMER_DELAY = 80;

    private Runnable onCompletado;
    private java.util.function.BiConsumer<Integer, String> onTelemetryUpdate;
    private java.util.function.BiConsumer<Double, Integer> onRutaUpdate;

    public TrackingDijkstraPanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout());
        setOpaque(false);

        mapPanel = new MapPanel();
        mapPanel.setGrafo(model.getGrafoParroquias());
        mapPanel.setOnLayoutReady(this::aplicarRutaPendiente);
        add(mapPanel, BorderLayout.CENTER);
    }

    private String parroquiaPendiente;
    private boolean animacionPendiente;

    public void calcularRuta(String parroquiaDestino) {
        if (parroquiaDestino == null || parroquiaDestino.isEmpty()
                || parroquiaDestino.equals("Iñaquito")) return;

        this.destinoActual = parroquiaDestino;

        Dijkstra.ResultadoDijkstra resultado = Dijkstra.calcularDesdeInaquito(
                model.getGrafoParroquias(), parroquiaDestino);

        if (resultado.isEncontrado() && resultado.getCamino().size() >= 2) {
            this.rutaActual = resultado.getCamino();
            this.distanciaMinutos = resultado.getDistanciaTotalMinutos();

            if (!mapPanel.isLayoutReady()) {
                this.parroquiaPendiente = parroquiaDestino;
                this.animacionPendiente = true;
                mapPanel.setRutaDijkstra(rutaActual, parroquiaDestino);
                return;
            }

            mapPanel.setRutaDijkstra(rutaActual, parroquiaDestino);
            iniciarAnimacion();
        }
    }

    public void calcularRuta(String parroquiaDestino, String referencia) {
        calcularRuta(parroquiaDestino);
    }

    private void aplicarRutaPendiente() {
        if (animacionPendiente && parroquiaPendiente != null && rutaActual != null) {
            animacionPendiente = false;
            parroquiaPendiente = null;
            iniciarAnimacion();
        }
    }

    private void iniciarAnimacion() {
        detenerAnimacion();
        progress = 0.0;
        mapPanel.setProgress(0.0);

        double animacionMs = Math.max(2000, distanciaMinutos * 1000);
        double avancePorTick = TIMER_DELAY / animacionMs;
        double distanciaTotalKm = distanciaMinutos * (30.0 / 60.0);

        timer = new Timer(TIMER_DELAY, e -> {
            progress += avancePorTick;

            if (progress >= 1.0) {
                progress = 1.0;
                mapPanel.setProgress(progress);
                if (onTelemetryUpdate != null) {
                    onTelemetryUpdate.accept(0, "Entregado");
                }
                if (onRutaUpdate != null) {
                    onRutaUpdate.accept(0.0, 0);
                }
                timer.stop();
                if (onCompletado != null) {
                    onCompletado.run();
                }
                return;
            }

            double distanciaRestante = distanciaTotalKm * (1.0 - progress);
            int tiempoRestante = (int) (distanciaRestante / (30.0 / 60.0));
            if (onTelemetryUpdate != null) {
                onTelemetryUpdate.accept(30, "Despejado");
            }
            if (onRutaUpdate != null) {
                onRutaUpdate.accept(distanciaRestante, tiempoRestante);
            }

            mapPanel.setProgress(progress);
        });

        timer.start();
    }

    public void detenerAnimacion() {
        if (timer != null) {
            timer.stop();
        }
    }

    public void limpiar() {
        detenerAnimacion();
        progress = 0.0;
        destinoActual = null;
        rutaActual = null;
        distanciaMinutos = 0;
        mapPanel.limpiarRuta();
    }

    public MapPanel getMapPanel() {
        return mapPanel;
    }

    public String getDestinoActual() {
        return destinoActual;
    }

    public int getDistanciaMinutos() {
        return distanciaMinutos;
    }

    public List<NodoParroquia> getRutaActual() {
        return rutaActual;
    }

    public void setOnCompletado(Runnable r) {
        this.onCompletado = r;
    }

    public void setOnTelemetryUpdate(java.util.function.BiConsumer<Integer, String> callback) {
        this.onTelemetryUpdate = callback;
    }

    public void setOnRutaUpdate(java.util.function.BiConsumer<Double, Integer> callback) {
        this.onRutaUpdate = callback;
    }

    @Override
    public void updateProgress(double progress) {
        mapPanel.setProgress(progress);
    }

    @Override
    public void updateTelemetry(int speed, String traffic) {
    }

    @Override
    public void updateState(int state) {
    }

    @Override
    public void showError() {
    }

    @Override
    public void hideError() {
    }
}