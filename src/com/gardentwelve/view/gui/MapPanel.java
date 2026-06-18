package com.gardentwelve.view.gui;

import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;

public class MapPanel extends JPanel {

    private double progress = 0.0; // 0.0 to 1.0
    private boolean isError = false;

    public MapPanel() {
        setOpaque(false);
    }

    public void setProgress(double progress) {
        this.progress = Math.max(0.0, Math.min(1.0, progress));
        repaint();
    }
    
    public void setError(boolean isError) {
        this.isError = isError;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (isError) return;

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // Control points for the Bezier curve (simulating a route on a map)
        Point p0 = new Point(w / 4, h - 100); // Start (Almacén)
        Point p1 = new Point(w / 2, h - 100);
        Point p2 = new Point(w / 2, 100);
        Point p3 = new Point(w - 50, 100);    // End (Destino)

        // Draw inactive path
        Path2D.Double fullPath = new Path2D.Double();
        fullPath.moveTo(p0.x, p0.y);
        fullPath.curveTo(p1.x, p1.y, p2.x, p2.y, p3.x, p3.y);
        
        g2.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(GardenTheme.COLOR_RUTA_INACTIVA);
        g2.draw(fullPath);

        // Draw active path (up to current progress)
        if (progress > 0) {
            Path2D.Double activePath = new Path2D.Double();
            activePath.moveTo(p0.x, p0.y);
            
            // Approximate bezier curve segment by plotting points
            int segments = 100;
            int drawSegments = (int)(segments * progress);
            
            Point currentPos = new Point(p0.x, p0.y);
            
            for (int i = 1; i <= drawSegments; i++) {
                double t = i / (double)segments;
                double x = Math.pow(1-t, 3)*p0.x + 3*Math.pow(1-t, 2)*t*p1.x + 3*(1-t)*Math.pow(t, 2)*p2.x + Math.pow(t, 3)*p3.x;
                double y = Math.pow(1-t, 3)*p0.y + 3*Math.pow(1-t, 2)*t*p1.y + 3*(1-t)*Math.pow(t, 2)*p2.y + Math.pow(t, 3)*p3.y;
                activePath.lineTo(x, y);
                currentPos.setLocation(x, y);
            }
            
            // Draw active path with dashed stroke to match mockup
            float[] dash = {15.0f, 10.0f};
            g2.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 0, dash, 0));
            g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
            g2.draw(activePath);
            
            // Draw truck/vehicle indicator
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(currentPos.x - 15, currentPos.y - 10, 30, 20, 8, 8);
            
            // Label for vehicle
            g2.setFont(GardenTheme.FONT_BOLD);
            g2.drawString("Unidad AB-123", currentPos.x - 40, currentPos.y - 15);
        }

        // Draw Start Node
        g2.setColor(GardenTheme.COLOR_FONDO_PRINCIPAL);
        g2.fillOval(p0.x - 10, p0.y - 10, 20, 20);
        g2.setStroke(new BasicStroke(4));
        g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        g2.drawOval(p0.x - 10, p0.y - 10, 20, 20);
        g2.drawString("Almacén", p0.x - 20, p0.y + 25);

        // Draw End Node
        g2.setColor(GardenTheme.COLOR_FONDO_PRINCIPAL);
        g2.fillOval(p3.x - 10, p3.y - 10, 20, 20);
        g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        g2.drawOval(p3.x - 10, p3.y - 10, 20, 20);
        g2.fillOval(p3.x - 4, p3.y - 4, 8, 8);
        
        g2.setColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        g2.fillRoundRect(p3.x - 30, p3.y + 15, 80, 25, 10, 10);
        g2.setColor(GardenTheme.COLOR_FONDO_PRINCIPAL);
        g2.drawString("Destino Final", p3.x - 25, p3.y + 32);

        g2.dispose();
    }
}
