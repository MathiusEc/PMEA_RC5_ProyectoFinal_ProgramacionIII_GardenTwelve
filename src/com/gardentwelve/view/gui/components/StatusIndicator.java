package com.gardentwelve.view.gui.components;

import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class StatusIndicator extends JPanel {

    private Color color;
    private boolean isPulse;

    public StatusIndicator(Color color, boolean isPulse) {
        this.color = color;
        this.isPulse = isPulse;
        setOpaque(false);
        setPreferredSize(new Dimension(24, 24));
    }
    
    public void setColor(Color color) {
        this.color = color;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        if (isPulse && color.equals(GardenTheme.COLOR_VERDE_PRIMARIO)) {
            g2.setColor(GardenTheme.COLOR_VERDE_OSCURO);
            g2.fillOval(centerX - 10, centerY - 10, 20, 20);
        }

        g2.setColor(color);
        g2.fillOval(centerX - 6, centerY - 6, 12, 12);

        g2.dispose();
    }
}
