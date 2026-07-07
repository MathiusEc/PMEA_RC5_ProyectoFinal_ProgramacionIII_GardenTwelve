package com.gardentwelve.view.gui;

import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;
import java.util.function.Consumer;

public class SidebarPanel extends JPanel {

    private Consumer<String> onNavigate;
    private Runnable onLogout;
    private JPanel currentActiveItem;

    public SidebarPanel(Consumer<String> onNavigate) {
        this(onNavigate, null, new String[]{
            "Rastreo Activo", "Panel General", "Envios", "Historial",
            "Clientes", "Repartidores", "Paquetes", "Intentos Fallidos", "Configuracion"
        });
    }

    public SidebarPanel(Consumer<String> onNavigate, String[] menuOptions) {
        this(onNavigate, null, menuOptions);
    }

    public SidebarPanel(Consumer<String> onNavigate, Runnable onLogout, String[] menuOptions) {
        this.onNavigate = onNavigate;
        this.onLogout = onLogout;
        setLayout(new BorderLayout());
        setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        setPreferredSize(new Dimension(240, 0));
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, GardenTheme.COLOR_FONDO_TARJETAS));

        // Logo Area
        JPanel logoPanel = new JPanel();
        logoPanel.setOpaque(false);
        logoPanel.setPreferredSize(new Dimension(240, 80));
        JLabel logoLabel = new JLabel(" GardenTwelve");
        try {
            java.awt.Image img = new javax.swing.ImageIcon("logo.png").getImage();
            // Escalar el logo para que se vea bien en el panel (32x32 píxeles)
            java.awt.Image scaledImg = img.getScaledInstance(32, 32, java.awt.Image.SCALE_SMOOTH);
            logoLabel.setIcon(new javax.swing.ImageIcon(scaledImg));
        } catch (Exception e) {
            logoLabel.setText("  \u2714 GardenTwelve"); // Fallback si no encuentra la imagen
        }
        
        logoLabel.setFont(GardenTheme.FONT_TITLE);
        logoLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        logoPanel.add(logoLabel);
        add(logoPanel, BorderLayout.NORTH);

        // Menu Items
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setOpaque(false);
        
        for (int i = 0; i < menuOptions.length; i++) {
            menuPanel.add(createMenuItem(menuOptions[i], i == 0));
        }

        add(menuPanel, BorderLayout.CENTER);

        // Bottom area (Cerrar sesión)
        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.setPreferredSize(new Dimension(240, 60));
        JLabel logoutLabel = new JLabel("Cerrar Sesión");
        logoutLabel.setFont(GardenTheme.FONT_BOLD);
        logoutLabel.setForeground(GardenTheme.COLOR_ROJO_ERROR);
        logoutLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (onLogout != null) {
                    onLogout.run();
                }
            }
        });
        bottomPanel.add(logoutLabel);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createMenuItem(String text, boolean isActive) {
        JPanel item = new JPanel(new BorderLayout());
        item.setMaximumSize(new Dimension(220, 40));
        item.setPreferredSize(new Dimension(220, 40));
        item.setOpaque(true);
        item.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel label = new JLabel("  " + (isActive ? "\u25CF " : "\u25CB ") + text);
        label.setFont(GardenTheme.FONT_REGULAR);
        label.setForeground(isActive ? GardenTheme.COLOR_VERDE_PRIMARIO : GardenTheme.COLOR_TEXTO_SECUNDARIO);
        item.add(label, BorderLayout.CENTER);

        if (isActive) {
            item.setBackground(GardenTheme.COLOR_VERDE_OSCURO);
            item.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, GardenTheme.COLOR_VERDE_PRIMARIO),
                BorderFactory.createEmptyBorder(0, 10, 0, 0)
            ));
            currentActiveItem = item;
        } else {
            item.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
            item.setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 0));
        }

        item.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Update active state visual
                if (currentActiveItem != null) {
                    currentActiveItem.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
                    currentActiveItem.setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 0));
                    ((JLabel)currentActiveItem.getComponent(0)).setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
                }
                item.setBackground(GardenTheme.COLOR_VERDE_OSCURO);
                item.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 4, 0, 0, GardenTheme.COLOR_VERDE_PRIMARIO),
                    BorderFactory.createEmptyBorder(0, 10, 0, 0)
                ));
                label.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
                currentActiveItem = item;
                
                if (onNavigate != null) {
                    onNavigate.accept(text);
                }
            }
        });

        // Wrapper to add margins
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        wrapper.add(item, BorderLayout.CENTER);
        return wrapper;
    }
}
