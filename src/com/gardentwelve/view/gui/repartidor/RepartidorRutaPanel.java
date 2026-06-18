package com.gardentwelve.view.gui.repartidor;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.controller.TrackingSimulator;
import com.gardentwelve.controller.TrackingTarget;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.view.gui.ErrorPanel;
import com.gardentwelve.view.gui.MapPanel;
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

public class RepartidorRutaPanel extends JPanel implements TrackingTarget {

    private final AppModel model;
    private final Repartidor repartidor;
    private MapPanel mapPanel;
    private JLabel lblInfo;
    private ErrorPanel errorPanel;
    private JPanel mapContainer;
    private TrackingSimulator simulator;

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
        mapPanel = new MapPanel();
        mapContainer.add(mapPanel, BorderLayout.CENTER);

        errorPanel = new ErrorPanel(this::retryConnection);

        centerPanel.add(mapContainer, BorderLayout.CENTER);

        GardenCard infoCard = new GardenCard(15);
        infoCard.setLayout(new BoxLayout(infoCard, BoxLayout.Y_AXIS));
        infoCard.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        infoCard.setPreferredSize(new Dimension(300, 0));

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
    }

    public void actualizar() {
        if (repartidor == null) return;

        List<Envio> enviosAsignados = obtenerEnviosAsignados();

        StringBuilder info = new StringBuilder("<html><b>Entregas asignadas:</b><br><br>");
        double progresoTotal = 0.0;

        for (Envio e : enviosAsignados) {
            info.append("- ").append(e.getCodigoGuia())
                .append(" (").append(e.getDestino()).append(")<br>");

            EstadoEnvio estado = e.getEstado();
            if (estado == EstadoEnvio.ENTREGADO) progresoTotal += 1.0;
            else if (estado == EstadoEnvio.EN_DESTINO || estado == EstadoEnvio.EN_RUTA) progresoTotal += 0.6;
            else if (estado == EstadoEnvio.EN_DESPACHO) progresoTotal += 0.3;
        }

        info.append("</html>");
        lblInfo.setText(info.toString());

        double progreso = enviosAsignados.isEmpty() ? 0.0 : progresoTotal / enviosAsignados.size();
        mapPanel.setProgress(progreso);
        mapPanel.repaint();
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
        simulator = new TrackingSimulator(this, model);
        simulator.start();
        List<Envio> enviosAsignados = obtenerEnviosAsignados();
        if (!enviosAsignados.isEmpty()) {
            simulator.simulateEnvio(enviosAsignados.get(0));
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
        // No hay TelemetryPanel en RepartidorRutaPanel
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
}
