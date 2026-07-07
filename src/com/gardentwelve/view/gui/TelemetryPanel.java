package com.gardentwelve.view.gui;

import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class TelemetryPanel extends GardenCard {

    private JLabel velocidadLabel;
    private JLabel traficoLabel;
    private JLabel distanciaLabel;
    private JLabel tiempoLabel;

    public TelemetryPanel() {
        super(15);
        setLayout(new BorderLayout());
        setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Telemetria del Vehiculo");
        title.setFont(GardenTheme.FONT_BOLD);
        title.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(title, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridLayout(2, 2, 20, 5));
        content.setOpaque(false);
        content.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));

        // Velocidad
        JPanel velPanel = new JPanel();
        velPanel.setLayout(new BoxLayout(velPanel, BoxLayout.Y_AXIS));
        velPanel.setOpaque(false);
        JLabel velTitle = new JLabel("Velocidad");
        velTitle.setFont(GardenTheme.FONT_REGULAR);
        velTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        velocidadLabel = new JLabel("0 km/h");
        velocidadLabel.setFont(GardenTheme.FONT_TITLE);
        velocidadLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        velPanel.add(velTitle);
        velPanel.add(velocidadLabel);

        // Trafico
        JPanel trafPanel = new JPanel();
        trafPanel.setLayout(new BoxLayout(trafPanel, BoxLayout.Y_AXIS));
        trafPanel.setOpaque(false);
        JLabel trafTitle = new JLabel("Trafico");
        trafTitle.setFont(GardenTheme.FONT_REGULAR);
        trafTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        traficoLabel = new JLabel("Esperando");
        traficoLabel.setFont(GardenTheme.FONT_TITLE);
        traficoLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        trafPanel.add(trafTitle);
        trafPanel.add(traficoLabel);

        // Distancia restante
        JPanel distPanel = new JPanel();
        distPanel.setLayout(new BoxLayout(distPanel, BoxLayout.Y_AXIS));
        distPanel.setOpaque(false);
        JLabel distTitle = new JLabel("Distancia Restante");
        distTitle.setFont(GardenTheme.FONT_REGULAR);
        distTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        distanciaLabel = new JLabel("-- km");
        distanciaLabel.setFont(GardenTheme.FONT_TITLE);
        distanciaLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        distPanel.add(distTitle);
        distPanel.add(distanciaLabel);

        // Tiempo estimado
        JPanel tiempoPanel = new JPanel();
        tiempoPanel.setLayout(new BoxLayout(tiempoPanel, BoxLayout.Y_AXIS));
        tiempoPanel.setOpaque(false);
        JLabel tiempoTitle = new JLabel("Tiempo Estimado");
        tiempoTitle.setFont(GardenTheme.FONT_REGULAR);
        tiempoTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        tiempoLabel = new JLabel("-- min");
        tiempoLabel.setFont(GardenTheme.FONT_TITLE);
        tiempoLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        tiempoPanel.add(tiempoTitle);
        tiempoPanel.add(tiempoLabel);

        content.add(velPanel);
        content.add(trafPanel);
        content.add(distPanel);
        content.add(tiempoPanel);

        add(content, BorderLayout.CENTER);
    }

    public void updateTelemetry(int velocidad, String trafico) {
        velocidadLabel.setText(velocidad + " km/h");
        traficoLabel.setText(trafico);

        if (trafico.contains("Despejado")) {
            traficoLabel.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        } else if (trafico.contains("Entregado")) {
            traficoLabel.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        } else {
            traficoLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        }
    }

    public void updateRuta(double distanciaRestanteKm, int tiempoEstimadoMin) {
        if (distanciaRestanteKm <= 0) {
            distanciaLabel.setText("-- km");
            tiempoLabel.setText("-- min");
        } else {
            distanciaLabel.setText(String.format("%.1f km", distanciaRestanteKm));
            tiempoLabel.setText(tiempoEstimadoMin + " min");
        }
    }
}
