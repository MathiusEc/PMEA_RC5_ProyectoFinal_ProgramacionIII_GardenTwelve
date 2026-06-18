package com.gardentwelve.view.gui.components;

import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class GardenCard extends JPanel {

    private int radius;

    public GardenCard(int radius) {
        this.radius = radius;
        setOpaque(false);
        setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
    }
    
    public GardenCard() {
        this(15);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        
        // Borde muy sutil
        g2.setColor(GardenTheme.COLOR_RUTA_INACTIVA);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();
        
        super.paintComponent(g);
    }
}
