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

    public TelemetryPanel() {
        super(15);
        setLayout(new BorderLayout());
        setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("Telemetría del Vehículo");
        title.setFont(GardenTheme.FONT_BOLD);
        title.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(title, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridLayout(1, 2, 20, 0));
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

        // Tráfico
        JPanel trafPanel = new JPanel();
        trafPanel.setLayout(new BoxLayout(trafPanel, BoxLayout.Y_AXIS));
        trafPanel.setOpaque(false);
        JLabel trafTitle = new JLabel("Tráfico");
        trafTitle.setFont(GardenTheme.FONT_REGULAR);
        trafTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        traficoLabel = new JLabel("Esperando");
        traficoLabel.setFont(GardenTheme.FONT_TITLE);
        traficoLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        trafPanel.add(trafTitle);
        trafPanel.add(traficoLabel);

        content.add(velPanel);
        content.add(trafPanel);

        add(content, BorderLayout.CENTER);
    }

    public void updateTelemetry(int velocidad, String trafico) {
        velocidadLabel.setText(velocidad + " km/h");
        traficoLabel.setText(trafico);
        
        if (trafico.equals("Despejado")) {
            traficoLabel.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        } else {
            traficoLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        }
    }
}
