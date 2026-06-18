package com.gardentwelve.view.gui.components;

import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GardenButton extends JButton {

    private boolean isDestructive;
    private Color hoverColor;
    private Color defaultColor;

    public GardenButton(String text) {
        this(text, false);
    }

    public GardenButton(String text, boolean isDestructive) {
        super(text);
        this.isDestructive = isDestructive;
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setFont(GardenTheme.FONT_BOLD);
        setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        defaultColor = isDestructive ? GardenTheme.COLOR_ROJO_ERROR : GardenTheme.COLOR_VERDE_PRIMARIO;
        hoverColor = defaultColor.darker();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(defaultColor);
            }
        });
        
        setBackground(defaultColor);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
        super.paintComponent(g2);
        g2.dispose();
    }
}
