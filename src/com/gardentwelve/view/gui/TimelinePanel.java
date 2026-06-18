package com.gardentwelve.view.gui;

import com.gardentwelve.view.gui.components.StatusIndicator;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;

public class TimelinePanel extends JPanel {

    private int currentStateIndex = 0; // 0: Almacén, 1: En Ruta, 2: Entregado
    private StatusItem item1, item2, item3;

    public TimelinePanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        item3 = new StatusItem("Paquete Entregado", "Firma digital confirmada", false);
        item2 = new StatusItem("En Ruta de Entrega", "El vehículo se dirige a su domicilio", false);
        item1 = new StatusItem("Procesado en Almacén", "Paquete escaneado y asignado", true);

        add(item3);
        add(Box.createVerticalStrut(40));
        add(item2);
        add(Box.createVerticalStrut(40));
        add(item1);
        
        updateState(0);
    }

    public void updateState(int stateIndex) {
        this.currentStateIndex = stateIndex;
        
        item1.setActive(stateIndex >= 0, stateIndex == 0);
        item2.setActive(stateIndex >= 1, stateIndex == 1);
        item3.setActive(stateIndex >= 2, stateIndex == 2);
        
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw the connecting vertical line
        g.setColor(GardenTheme.COLOR_RUTA_INACTIVA);
        int lineX = 20 + 12; // padding + half of indicator width
        g.drawLine(lineX, 40, lineX, getHeight() - 40);
    }

    private class StatusItem extends JPanel {
        private StatusIndicator indicator;
        private JLabel titleLabel;
        private JLabel actualBadge;

        public StatusItem(String title, String subtitle, boolean isActive) {
            setLayout(new BorderLayout(15, 0));
            setOpaque(false);

            indicator = new StatusIndicator(GardenTheme.COLOR_RUTA_INACTIVA, false);
            add(indicator, BorderLayout.WEST);

            JPanel textPanel = new JPanel();
            textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
            textPanel.setOpaque(false);

            JPanel titlePanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
            titlePanel.setOpaque(false);
            
            titleLabel = new JLabel(title);
            titleLabel.setFont(GardenTheme.FONT_BOLD);
            titleLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
            
            actualBadge = new JLabel(" ACTUAL");
            actualBadge.setFont(GardenTheme.FONT_REGULAR);
            actualBadge.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
            actualBadge.setVisible(false);

            titlePanel.add(titleLabel);
            titlePanel.add(actualBadge);

            JLabel subtitleLabel = new JLabel(subtitle);
            subtitleLabel.setFont(GardenTheme.FONT_REGULAR);
            subtitleLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

            textPanel.add(titlePanel);
            textPanel.add(subtitleLabel);

            add(textPanel, BorderLayout.CENTER);
            setActive(isActive, isActive);
        }

        public void setActive(boolean isCompleted, boolean isCurrent) {
            if (isCurrent) {
                indicator.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
                titleLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
                actualBadge.setVisible(true);
            } else if (isCompleted) {
                indicator.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
                titleLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
                actualBadge.setVisible(false);
            } else {
                indicator.setColor(GardenTheme.COLOR_RUTA_INACTIVA);
                titleLabel.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
                actualBadge.setVisible(false);
            }
        }
    }
}
