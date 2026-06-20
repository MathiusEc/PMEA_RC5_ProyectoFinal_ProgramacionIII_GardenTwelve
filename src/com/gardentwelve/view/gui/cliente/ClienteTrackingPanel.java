package com.gardentwelve.view.gui.cliente;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.controller.TrackingSimulator;
import com.gardentwelve.controller.TrackingTarget;
import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.view.gui.ErrorPanel;
import com.gardentwelve.view.gui.MapPanel;
import com.gardentwelve.view.gui.TimelinePanel;
import com.gardentwelve.view.gui.TelemetryPanel;
import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;

public class ClienteTrackingPanel extends JPanel implements TrackingTarget {

    private final AppModel model;
    private final Cliente cliente;
    private TimelinePanel timelinePanel;
    private MapPanel mapPanel;
    private TelemetryPanel telemetryPanel;
    private GardenCard arrivalCard;
    private JLabel lblSinEnvio;
    private ErrorPanel errorPanel;
    private JPanel mapContainer;
    private TrackingSimulator simulator;

    public ClienteTrackingPanel(AppModel model, Cliente cliente) {
        this.model = model;
        this.cliente = cliente;
        setLayout(new BorderLayout());
        setOpaque(false);

        // Left Panel (ETA + Timeline)
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setOpaque(false);
        leftPanel.setPreferredSize(new Dimension(350, 0));
        leftPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 0, 1, GardenTheme.COLOR_FONDO_TARJETAS),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // Arrival Time Card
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

        JLabel originVal = new JLabel("Origen: Almacen Norte");
        originVal.setFont(GardenTheme.FONT_REGULAR);
        originVal.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        arrivalCard.add(arrivalTitle);
        arrivalCard.add(Box.createVerticalStrut(5));
        arrivalCard.add(timePanel);
        arrivalCard.add(Box.createVerticalStrut(10));
        arrivalCard.add(originVal);

        leftPanel.add(arrivalCard, BorderLayout.NORTH);

        // Timeline
        timelinePanel = new TimelinePanel();
        leftPanel.add(timelinePanel, BorderLayout.CENTER);

        // Contact button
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

        // Right Panel (Map + Telemetry)
        JPanel rightContainer = new JPanel(new BorderLayout());
        rightContainer.setOpaque(false);

        mapContainer = new JPanel(new BorderLayout());
        mapContainer.setOpaque(false);
        mapPanel = new MapPanel();
        mapContainer.add(mapPanel, BorderLayout.CENTER);

        errorPanel = new ErrorPanel(this::retryConnection);

        rightContainer.add(mapContainer, BorderLayout.CENTER);

        JPanel bottomMapPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 30, 30));
        bottomMapPanel.setOpaque(false);
        telemetryPanel = new TelemetryPanel();
        telemetryPanel.setPreferredSize(new Dimension(300, 100));
        bottomMapPanel.add(telemetryPanel);

        rightContainer.add(bottomMapPanel, BorderLayout.SOUTH);

        add(rightContainer, BorderLayout.CENTER);

        lblSinEnvio = new JLabel("No tienes envios activos en este momento");
        lblSinEnvio.setFont(GardenTheme.FONT_SUBTITLE);
        lblSinEnvio.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        lblSinEnvio.setHorizontalAlignment(JLabel.CENTER);
        lblSinEnvio.setVisible(false);

        actualizar();
    }

    public void actualizar() {
        List<Envio> enviosCliente = obtenerEnviosCliente();

        if (enviosCliente.isEmpty()) {
            arrivalCard.setVisible(false);
            timelinePanel.setVisible(false);
            mapPanel.setVisible(false);
            telemetryPanel.setVisible(false);
            lblSinEnvio.setVisible(true);
            add(lblSinEnvio, BorderLayout.CENTER);
        } else {
            arrivalCard.setVisible(true);
            timelinePanel.setVisible(true);
            mapPanel.setVisible(true);
            telemetryPanel.setVisible(true);
            lblSinEnvio.setVisible(false);
            remove(lblSinEnvio);

            Envio envioActivo = enviosCliente.get(0);
            actualizarTracking(envioActivo);
        }
    }

    private void actualizarTracking(Envio envio) {
        int estado = 0;
        double progress = 0.0;
        int speed = 0;
        String traffic = "Despejado";

        EstadoEnvio estadoEnvio = envio.getEstado();
        if (estadoEnvio == EstadoEnvio.REGISTRADO) {
            estado = 0;
            progress = 0.0;
            speed = 0;
        } else if (estadoEnvio == EstadoEnvio.EN_DESPACHO) {
            estado = 1;
            progress = 0.3;
            speed = 35;
        } else if (estadoEnvio == EstadoEnvio.EN_RUTA) {
            estado = 2;
            progress = 0.6;
            speed = 45;
        } else if (estadoEnvio == EstadoEnvio.EN_DESTINO) {
            estado = 3;
            progress = 0.9;
            speed = 20;
        } else if (estadoEnvio == EstadoEnvio.ENTREGADO) {
            estado = 4;
            progress = 1.0;
            speed = 0;
        }

        timelinePanel.updateState(estado);
        mapPanel.setProgress(progress);
        telemetryPanel.updateTelemetry(speed, traffic);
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
            simulator = new TrackingSimulator(this, model);
            simulator.start();
            simulator.simulateEnvio(enviosCliente.get(0));
        }
    }

    private void retryConnection() {
        if (simulator != null) {
            simulator.retryConnection();
        }
    }

    @Override
    public void updateProgress(double progress) {
        mapPanel.setProgress(progress);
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
        mapContainer.remove(mapPanel);
        mapContainer.add(errorPanel, BorderLayout.CENTER);
        mapContainer.revalidate();
        mapContainer.repaint();
    }

    @Override
    public void hideError() {
        mapContainer.remove(errorPanel);
        mapContainer.add(mapPanel, BorderLayout.CENTER);
        mapContainer.revalidate();
        mapContainer.repaint();
    }
}
