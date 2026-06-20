package com.gardentwelve.view.gui;

import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;

public class TrackingPanel extends JPanel {

    private TimelinePanel timelinePanel;
    private MapPanel mapPanel;
    private TelemetryPanel telemetryPanel;
    private ErrorPanel errorPanel;
    private JPanel rightContainer;
    private GardenCard arrivalCard;

    public TrackingPanel() {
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
        
        JLabel originVal = new JLabel("Origen: Almacén Norte");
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
            new com.gardentwelve.view.gui.components.GardenButton("Contactar Soporte Logístico");
        contactBtn.setPreferredSize(new Dimension(300, 40));
        contactBtn.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL); // Make it outline-like
        contactBtn.setBorderPainted(true);
        contactBtn.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(contactBtn);
        leftPanel.add(btnPanel, BorderLayout.SOUTH);

        add(leftPanel, BorderLayout.WEST);

        // Right Panel (Map + Telemetry)
        rightContainer = new JPanel(new BorderLayout());
        rightContainer.setOpaque(false);
        
        mapPanel = new MapPanel();
        rightContainer.add(mapPanel, BorderLayout.CENTER);
        
        JPanel bottomMapPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 30, 30));
        bottomMapPanel.setOpaque(false);
        telemetryPanel = new TelemetryPanel();
        telemetryPanel.setPreferredSize(new Dimension(300, 100));
        bottomMapPanel.add(telemetryPanel);
        
        rightContainer.add(bottomMapPanel, BorderLayout.SOUTH);
        
        // Error Panel (hidden by default)
        errorPanel = new ErrorPanel(this::reconnect);
        
        add(rightContainer, BorderLayout.CENTER);
    }

    public void updateTrackingState(int state, double progress, int speed, String traffic) {
        timelinePanel.updateState(state);
        mapPanel.setProgress(progress);
        telemetryPanel.updateTelemetry(speed, traffic);
    }

    public void showError() {
        remove(rightContainer);
        add(errorPanel, BorderLayout.CENTER);
        arrivalCard.setVisible(false);
        timelinePanel.setVisible(false);
        revalidate();
        repaint();
    }

    private void reconnect() {
        remove(errorPanel);
        add(rightContainer, BorderLayout.CENTER);
        arrivalCard.setVisible(true);
        timelinePanel.setVisible(true);
        revalidate();
        repaint();
    }
}
