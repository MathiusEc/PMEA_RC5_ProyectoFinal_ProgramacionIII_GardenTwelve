package com.gardentwelve.view.gui.admin;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.controller.Dijkstra;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.view.gui.ErrorPanel;
import com.gardentwelve.view.gui.TrackingDijkstraPanel;
import com.gardentwelve.view.gui.TelemetryPanel;
import com.gardentwelve.view.gui.theme.GardenTheme;
import com.gardentwelve.view.gui.components.GardenCard;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class AdminMapPanel extends JPanel {

    private final AppModel model;
    private JComboBox<String> cmbEnvios;
    private TrackingDijkstraPanel trackingDijkstra;
    private TelemetryPanel telemetryPanel;
    private JLabel lblInfo;
    private ErrorPanel errorPanel;
    private JPanel mapContainer;
    private List<Envio> envios;
    private Timer refresher;

    public AdminMapPanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Rastreo Selectivo de Paquetes");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        topPanel.setOpaque(false);

        JLabel lblSelector = new JLabel("Seleccionar Envio:");
        lblSelector.setFont(GardenTheme.FONT_BOLD);
        lblSelector.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        cmbEnvios = new JComboBox<>();
        cmbEnvios.setPreferredSize(new Dimension(400, 30));
        cmbEnvios.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        cmbEnvios.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        cmbEnvios.addActionListener(e -> seleccionarEnvio());

        topPanel.add(lblSelector);
        topPanel.add(cmbEnvios);

        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);

        mapContainer = new JPanel(new BorderLayout());
        mapContainer.setOpaque(false);

        trackingDijkstra = new TrackingDijkstraPanel(model);
        trackingDijkstra.setOnTelemetryUpdate((speed, msg) -> telemetryPanel.updateTelemetry(speed, msg));
        trackingDijkstra.setOnRutaUpdate((dist, tiempo) -> telemetryPanel.updateRuta(dist, tiempo));
        mapContainer.add(trackingDijkstra, BorderLayout.CENTER);

        errorPanel = new ErrorPanel(() -> {});

        centerPanel.add(mapContainer, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);
        telemetryPanel = new TelemetryPanel();
        telemetryPanel.setPreferredSize(new Dimension(450, 160));
        bottomPanel.add(telemetryPanel);
        centerPanel.add(bottomPanel, BorderLayout.SOUTH);

        GardenCard infoCard = new GardenCard(15);
        infoCard.setLayout(new BoxLayout(infoCard, BoxLayout.Y_AXIS));
        infoCard.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        infoCard.setPreferredSize(new Dimension(320, 0));

        JLabel infoTitle = new JLabel("INFORMACION DEL ENVIO");
        infoTitle.setFont(GardenTheme.FONT_BOLD);
        infoTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        lblInfo = new JLabel("Seleccione un envio para ver detalles");
        lblInfo.setFont(GardenTheme.FONT_REGULAR);
        lblInfo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        infoCard.add(infoTitle);
        infoCard.add(Box.createVerticalStrut(15));
        infoCard.add(lblInfo);

        centerPanel.add(infoCard, BorderLayout.EAST);

        add(centerPanel, BorderLayout.CENTER);

        actualizarSelector();

        refresher = new Timer(3000, e -> {
            if (model.getCola().listarTodos().size() != envios.size()) {
                actualizarSelector();
            }
        });
        refresher.start();
    }

    public void actualizarSelector() {
        cmbEnvios.removeAllItems();
        envios = model.getCola().listarTodos();
        for (Envio e : envios) {
            String destino = e.getParroquiaDestino() != null && !e.getParroquiaDestino().isEmpty()
                    ? e.getParroquiaDestino()
                    : e.getDestino();
            cmbEnvios.addItem(e.getCodigoGuia() + " - " + destino);
        }
        if (!envios.isEmpty()) {
            cmbEnvios.setSelectedIndex(0);
        }
    }

    private void seleccionarEnvio() {
        int index = cmbEnvios.getSelectedIndex();
        if (index < 0 || index >= envios.size()) return;

        Envio envio = envios.get(index);
        String clienteNombre = envio.getCliente() != null
                ? envio.getCliente().getNombre() + " " + envio.getCliente().getApellido()
                : "N/A";

        String parroquia = envio.getParroquiaDestino() != null && !envio.getParroquiaDestino().isEmpty()
                ? envio.getParroquiaDestino()
                : null;

        String referencia = envio.getReferenciaDestino() != null && !envio.getReferenciaDestino().isEmpty()
                ? " (" + envio.getReferenciaDestino() + ")"
                : "";

        String destinoLabel = parroquia != null ? parroquia + referencia : envio.getDestino();

        lblInfo.setText("<html>"
                + "<b>Guia:</b> " + envio.getCodigoGuia() + "<br><br>"
                + "<b>Cliente:</b> " + clienteNombre + "<br><br>"
                + "<b>Destino:</b> " + destinoLabel + "<br><br>"
                + "<b>Peso:</b> " + envio.getPeso() + " kg<br><br>"
                + "<b>Estado:</b> " + envio.getEstado().getDescripcion() + "<br><br>"
                + "<b>Unidad:</b> GT-01"
                + "</html>");

        if (parroquia != null) {
            trackingDijkstra.calcularRuta(parroquia, envio.getReferenciaDestino());

            Dijkstra.ResultadoDijkstra resultado = Dijkstra.calcularDesdeInaquito(
                    model.getGrafoParroquias(), parroquia);
            if (resultado.isEncontrado() && resultado.getDistanciaTotalMinutos() > 0) {
                double distKm = resultado.getDistanciaTotalMinutos() * (30.0 / 60.0);
                int tiempoEst = resultado.getDistanciaTotalMinutos();
                telemetryPanel.updateRuta(distKm, tiempoEst);
            } else {
                telemetryPanel.updateRuta(0.0, 0);
            }
        } else {
            trackingDijkstra.limpiar();
            telemetryPanel.updateRuta(0.0, 0);
        }

        int speed = 0;
        String traffic = "Despejado";
        EstadoEnvio estadoEnvio = envio.getEstado();
        if (estadoEnvio == EstadoEnvio.EN_DESPACHO) {
            speed = 35;
        } else if (estadoEnvio == EstadoEnvio.EN_RUTA) {
            speed = 45;
        } else if (estadoEnvio == EstadoEnvio.EN_DESTINO) {
            speed = 20;
        } else if (estadoEnvio == EstadoEnvio.ENTREGADO) {
            speed = 0;
            traffic = "Entregado";
        }
        telemetryPanel.updateTelemetry(speed, traffic);
    }

    public void startSimulation() {
        if (!envios.isEmpty()) {
            seleccionarEnvio();
        }
    }

    public TrackingDijkstraPanel getTrackingDijkstra() {
        return trackingDijkstra;
    }
}