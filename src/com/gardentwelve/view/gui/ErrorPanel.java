package com.gardentwelve.view.gui;

import com.gardentwelve.view.gui.components.GardenButton;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Component;
import java.awt.Dimension;

public class ErrorPanel extends JPanel {

    private Runnable onRetry;

    public ErrorPanel(Runnable onRetry) {
        this.onRetry = onRetry;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);
        
        add(Box.createVerticalGlue());

        // Icon placeholder
        JLabel icon = new JLabel("\u26A0"); // Warning symbol
        icon.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 64));
        icon.setForeground(GardenTheme.COLOR_ROJO_ERROR);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(icon);
        
        add(Box.createVerticalStrut(20));

        JLabel title = new JLabel("Error de Conexión");
        title.setFont(GardenTheme.FONT_TITLE);
        title.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);
        
        add(Box.createVerticalStrut(10));

        JLabel subtitle = new JLabel("Se ha perdido la comunicación con el servidor de rastreo.");
        subtitle.setFont(GardenTheme.FONT_REGULAR);
        subtitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(subtitle);
        
        add(Box.createVerticalStrut(30));

        GardenButton retryBtn = new GardenButton("Reintentar Conexión");
        retryBtn.setMaximumSize(new Dimension(200, 40));
        retryBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        retryBtn.addActionListener(e -> {
            if (this.onRetry != null) {
                this.onRetry.run();
            }
        });
        add(retryBtn);

        add(Box.createVerticalGlue());
    }
}
