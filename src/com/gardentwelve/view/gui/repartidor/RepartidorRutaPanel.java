package com.gardentwelve.view.gui.repartidor;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.controller.TrackingTarget;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.view.gui.ErrorPanel;
import com.gardentwelve.view.gui.TrackingDijkstraPanel;
import com.gardentwelve.view.gui.TelemetryPanel;
import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;

public class RepartidorRutaPanel extends JPanel implements TrackingTarget {

    private final AppModel model;
    private final Repartidor repartidor;
    private TrackingDijkstraPanel trackingDijkstra;
    private TelemetryPanel telemetryPanel;
    private JLabel lblInfo;
    private JPanel mapContainer;
    private Envio envioActual;
    private Timer autoRefreshTimer;

    public RepartidorRutaPanel(AppModel model, Repartidor repartidor) {
        this.model = model;
        this.repartidor = repartidor;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Mi Ruta de Entregas");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);

        mapContainer = new JPanel(new BorderLayout());
        mapContainer.setOpaque(false);
        trackingDijkstra = new TrackingDijkstraPanel(model);
        trackingDijkstra.setOnTelemetryUpdate((speed, msg) -> telemetryPanel.updateTelemetry(speed, msg));
        mapContainer.add(trackingDijkstra, BorderLayout.CENTER);

        centerPanel.add(mapContainer, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);
        telemetryPanel = new TelemetryPanel();
        telemetryPanel.setPreferredSize(new Dimension(300, 100));
        bottomPanel.add(telemetryPanel);
        centerPanel.add(bottomPanel, BorderLayout.SOUTH);

        GardenCard infoCard = new GardenCard(15);
        infoCard.setLayout(new BoxLayout(infoCard, BoxLayout.Y_AXIS));
        infoCard.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        infoCard.setPreferredSize(new Dimension(320, 0));

        JLabel infoTitle = new JLabel("RUTA DEL DIA");
        infoTitle.setFont(GardenTheme.FONT_BOLD);
        infoTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        lblInfo = new JLabel("Cargando entregas...");
        lblInfo.setFont(GardenTheme.FONT_REGULAR);
        lblInfo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        infoCard.add(infoTitle);
        infoCard.add(Box.createVerticalStrut(15));
        infoCard.add(lblInfo);

        centerPanel.add(infoCard, BorderLayout.EAST);

        add(centerPanel, BorderLayout.CENTER);

        actualizar();

        autoRefreshTimer = new Timer(2000, e -> actualizar());
        autoRefreshTimer.start();
    }

    public void actualizar() {
        if (repartidor == null) return;

        List<Envio> enviosAsignados = obtenerEnviosAsignados();

        StringBuilder info = new StringBuilder("<html><b>Entregas asignadas:</b><br><br>");

        for (Envio e : enviosAsignados) {
            String destino = e.getParroquiaDestino() != null && !e.getParroquiaDestino().isEmpty()
                    ? e.getParroquiaDestino()
                    : e.getDestino();
            info.append("- ").append(e.getCodigoGuia())
                .append(" (").append(destino).append(")<br>");
        }

        info.append("</html>");
        lblInfo.setText(info.toString());

        // Mostrar ruta del primer envio con parroquia destino
        for (Envio e : enviosAsignados) {
            String parroquia = e.getParroquiaDestino();
            if (parroquia != null && !parroquia.isEmpty()) {
                envioActual = e;
                trackingDijkstra.calcularRuta(parroquia, e.getReferenciaDestino());
                int speed = 0;
                String traffic = "Despejado";
                if (e.getEstado() == EstadoEnvio.EN_DESPACHO) {
                    speed = 35;
                } else if (e.getEstado() == EstadoEnvio.EN_RUTA) {
                    speed = 45;
                } else if (e.getEstado() == EstadoEnvio.EN_DESTINO) {
                    speed = 20;
                }
                telemetryPanel.updateTelemetry(speed, traffic);
                return;
            }
        }
    }

    private List<Envio> obtenerEnviosAsignados() {
        List<Envio> asignados = new java.util.ArrayList<>();
        List<Envio> todosEnvios = model.getCola().listarTodos();

        for (Envio e : todosEnvios) {
            if (e.getRepartidor() != null && e.getRepartidor().getCedula().equals(repartidor.getCedula())) {
                asignados.add(e);
            }
        }

        if (asignados.isEmpty()) {
            for (Envio e : todosEnvios) {
                if (e.getEstado() == EstadoEnvio.EN_RUTA || e.getEstado() == EstadoEnvio.EN_DESPACHO) {
                    e.setRepartidor(repartidor);
                    asignados.add(e);
                    if (asignados.size() >= 3) break;
                }
            }
        }

        return asignados;
    }

    public void startSimulation() {
        actualizar();
    }

    @Override
    public void updateProgress(double progress) {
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