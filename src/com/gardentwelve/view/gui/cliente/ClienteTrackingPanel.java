package com.gardentwelve.view.gui.cliente;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.controller.Dijkstra;
import com.gardentwelve.controller.TrackingTarget;
import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.view.gui.TrackingDijkstraPanel;
import com.gardentwelve.view.gui.TimelinePanel;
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

public class ClienteTrackingPanel extends JPanel implements TrackingTarget {

    private final AppModel model;
    private final Cliente cliente;
    private TimelinePanel timelinePanel;
    private TrackingDijkstraPanel trackingDijkstra;
    private TelemetryPanel telemetryPanel;
    private GardenCard arrivalCard;
    private JLabel lblSinEnvio;
    private JPanel mapContainer;
    private Timer autoRefreshTimer;

    public ClienteTrackingPanel(AppModel model, Cliente cliente) {
        this.model = model;
        this.cliente = cliente;
        setLayout(new BorderLayout());
        setOpaque(false);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setOpaque(false);
        leftPanel.setPreferredSize(new Dimension(350, 0));
        leftPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 0, 1, GardenTheme.COLOR_FONDO_TARJETAS),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        arrivalCard = new GardenCard(15);
        arrivalCard.setLayout(new BoxLayout(arrivalCard, BoxLayout.Y_AXIS));
        arrivalCard.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel arrivalTitle = new JLabel("LLEGADA ESTIMADA");
        arrivalTitle.setFont(GardenTheme.FONT_BOLD);
        arrivalTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        JPanel timePanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        timePanel.setOpaque(false);
        JLabel timeVal = new JLabel("14:30 ");
        timeVal.setFont(GardenTheme.FONT_LARGE_NUMBER);
        timeVal.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        JLabel timeSuffix = new JLabel("HRS");
        timeSuffix.setFont(GardenTheme.FONT_REGULAR);
        timeSuffix.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        timePanel.add(timeVal);
        timePanel.add(timeSuffix);

        JLabel originVal = new JLabel("Origen: Iñaquito (Almacen Central)");
        originVal.setFont(GardenTheme.FONT_REGULAR);
        originVal.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        arrivalCard.add(arrivalTitle);
        arrivalCard.add(Box.createVerticalStrut(5));
        arrivalCard.add(timePanel);
        arrivalCard.add(Box.createVerticalStrut(10));
        arrivalCard.add(originVal);

        leftPanel.add(arrivalCard, BorderLayout.NORTH);

        timelinePanel = new TimelinePanel();
        leftPanel.add(timelinePanel, BorderLayout.CENTER);

        com.gardentwelve.view.gui.components.GardenButton contactBtn =
            new com.gardentwelve.view.gui.components.GardenButton("Contactar Soporte Logistico");
        contactBtn.setPreferredSize(new Dimension(300, 40));
        contactBtn.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        contactBtn.setBorderPainted(true);
        contactBtn.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(contactBtn);
        leftPanel.add(btnPanel, BorderLayout.SOUTH);

        add(leftPanel, BorderLayout.WEST);

        JPanel rightContainer = new JPanel(new BorderLayout());
        rightContainer.setOpaque(false);

        mapContainer = new JPanel(new BorderLayout());
        mapContainer.setOpaque(false);
        trackingDijkstra = new TrackingDijkstraPanel(model);
        trackingDijkstra.setOnTelemetryUpdate((speed, msg) -> telemetryPanel.updateTelemetry(speed, msg));
        mapContainer.add(trackingDijkstra, BorderLayout.CENTER);

        rightContainer.add(mapContainer, BorderLayout.CENTER);

        JPanel bottomMapPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 30, 30));
        bottomMapPanel.setOpaque(false);
        telemetryPanel = new TelemetryPanel();
        telemetryPanel.setPreferredSize(new Dimension(450, 160));
        bottomMapPanel.add(telemetryPanel);

        rightContainer.add(bottomMapPanel, BorderLayout.SOUTH);

        add(rightContainer, BorderLayout.CENTER);

        lblSinEnvio = new JLabel("No tienes envios activos en este momento");
        lblSinEnvio.setFont(GardenTheme.FONT_SUBTITLE);
        lblSinEnvio.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        lblSinEnvio.setHorizontalAlignment(JLabel.CENTER);
        lblSinEnvio.setVisible(false);

        actualizar();

        autoRefreshTimer = new Timer(2000, e -> actualizar());
        autoRefreshTimer.start();
    }

    public void actualizar() {
        List<Envio> enviosCliente = obtenerEnviosCliente();

        if (enviosCliente.isEmpty()) {
            arrivalCard.setVisible(false);
            timelinePanel.setVisible(false);
            trackingDijkstra.setVisible(false);
            telemetryPanel.setVisible(false);
            lblSinEnvio.setVisible(true);
            add(lblSinEnvio, BorderLayout.CENTER);
        } else {
            arrivalCard.setVisible(true);
            timelinePanel.setVisible(true);
            trackingDijkstra.setVisible(true);
            telemetryPanel.setVisible(true);
            lblSinEnvio.setVisible(false);
            remove(lblSinEnvio);

            Envio envioActivo = enviosCliente.get(0);
            actualizarTracking(envioActivo);
        }
    }

    private void actualizarTracking(Envio envio) {
        int estado = 0;
        int speed = 0;
        String traffic = "Despejado";

        EstadoEnvio estadoEnvio = envio.getEstado();
        if (estadoEnvio == EstadoEnvio.REGISTRADO) {
            estado = 0;
            speed = 0;
        } else if (estadoEnvio == EstadoEnvio.EN_DESPACHO) {
            estado = 1;
            speed = 35;
        } else if (estadoEnvio == EstadoEnvio.EN_RUTA) {
            estado = 2;
            speed = 45;
        } else if (estadoEnvio == EstadoEnvio.EN_DESTINO) {
            estado = 3;
            speed = 20;
        } else if (estadoEnvio == EstadoEnvio.ENTREGADO) {
            estado = 4;
            speed = 0;
        }

        timelinePanel.updateState(estado);
        telemetryPanel.updateTelemetry(speed, traffic);

        String parroquia = envio.getParroquiaDestino() != null && !envio.getParroquiaDestino().isEmpty()
                ? envio.getParroquiaDestino()
                : null;
        if (parroquia != null) {
            trackingDijkstra.calcularRuta(parroquia, envio.getReferenciaDestino());

            Dijkstra.ResultadoDijkstra resultado = Dijkstra.calcularDesdeInaquito(
                    model.getGrafoParroquias(), parroquia);
            if (resultado.isEncontrado() && resultado.getDistanciaTotalMinutos() > 0) {
                double distKm = resultado.getDistanciaTotalMinutos() * (30.0 / 60.0);
                int tiempoEst = resultado.getDistanciaTotalMinutos();
                telemetryPanel.updateRuta(distKm, tiempoEst);
            }
        }
    }

    private List<Envio> obtenerEnviosCliente() {
        List<Envio> enviosCliente = new java.util.ArrayList<>();
        List<Envio> todosEnvios = model.getCola().listarTodos();

        for (Envio e : todosEnvios) {
            if (e.getCliente() != null && e.getCliente().getCedula().equals(cliente.getCedula())) {
                enviosCliente.add(e);
            }
        }

        return enviosCliente;
    }

    public void startSimulation() {
        List<Envio> enviosCliente = obtenerEnviosCliente();
        if (!enviosCliente.isEmpty()) {
            Envio envio = enviosCliente.get(0);
            String parroquia = envio.getParroquiaDestino() != null && !envio.getParroquiaDestino().isEmpty()
                    ? envio.getParroquiaDestino()
                    : null;
            if (parroquia != null) {
                trackingDijkstra.calcularRuta(parroquia, envio.getReferenciaDestino());
            }
        }
    }

    @Override
    public void updateProgress(double progress) {
    }

    @Override
    public void updateTelemetry(int speed, String traffic) {
        telemetryPanel.updateTelemetry(speed, traffic);
    }

    @Override
    public void updateState(int state) {
        timelinePanel.updateState(state);
    }

    @Override
    public void showError() {
    }

    @Override
    public void hideError() {
    }
}