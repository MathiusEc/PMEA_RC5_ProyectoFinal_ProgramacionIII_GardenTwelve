package com.gardentwelve.view.gui.admin;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.controller.TrackingSimulator;
import com.gardentwelve.controller.TrackingTarget;
import com.gardentwelve.model.Envio;
import com.gardentwelve.view.gui.ErrorPanel;
import com.gardentwelve.view.gui.MapPanel;
import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;

public class AdminMapPanel extends JPanel implements TrackingTarget {

    private final AppModel model;
    private JComboBox<String> cmbEnvios;
    private MapPanel mapPanel;
    private JLabel lblInfo;
    private ErrorPanel errorPanel;
    private JPanel mapContainer;
    private List<Envio> envios;
    private TrackingSimulator simulator;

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
        cmbEnvios.setPreferredSize(new Dimension(250, 30));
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
        mapPanel = new MapPanel();
        mapContainer.add(mapPanel, BorderLayout.CENTER);

        errorPanel = new ErrorPanel(this::retryConnection);

        centerPanel.add(mapContainer, BorderLayout.CENTER);

        GardenCard infoCard = new GardenCard(15);
        infoCard.setLayout(new BoxLayout(infoCard, BoxLayout.Y_AXIS));
        infoCard.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        infoCard.setPreferredSize(new Dimension(300, 0));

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
    }

    public void actualizarSelector() {
        cmbEnvios.removeAllItems();
        envios = model.getCola().listarTodos();
        for (Envio e : envios) {
            cmbEnvios.addItem(e.getCodigoGuia() + " - " + e.getDestino());
        }
        if (!envios.isEmpty()) {
            cmbEnvios.setSelectedIndex(0);
            seleccionarEnvio();
        }
    }

    private void seleccionarEnvio() {
        int index = cmbEnvios.getSelectedIndex();
        if (index < 0 || index >= envios.size()) return;

        Envio envio = envios.get(index);
        String clienteNombre = envio.getCliente() != null
                ? envio.getCliente().getNombre() + " " + envio.getCliente().getApellido()
                : "N/A";

        lblInfo.setText("<html>"
                + "<b>Guia:</b> " + envio.getCodigoGuia() + "<br><br>"
                + "<b>Cliente:</b> " + clienteNombre + "<br><br>"
                + "<b>Destino:</b> " + envio.getDestino() + "<br><br>"
                + "<b>Peso:</b> " + envio.getPeso() + " kg<br><br>"
                + "<b>Estado:</b> " + envio.getEstado().getDescripcion() + "<br><br>"
                + "<b>Unidad:</b> AB-123"
                + "</html>");

        if (simulator != null) {
            simulator.simulateEnvio(envio);
        }
    }

    public void startSimulation() {
        simulator = new TrackingSimulator(this, model);
        simulator.start();
        if (!envios.isEmpty()) {
            simulator.simulateEnvio(envios.get(0));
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
        // TelemetryPanel no está en AdminMapPanel, pero podemos agregarlo si es necesario
    }

    @Override
    public void updateState(int state) {
        // Actualizar estado si es necesario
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

    public MapPanel getMapPanel() {
        return mapPanel;
    }
}
