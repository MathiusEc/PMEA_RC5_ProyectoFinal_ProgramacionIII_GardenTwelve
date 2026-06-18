package com.gardentwelve.view.gui;

import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.Date;

import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.IntentoFallido;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.model.EstadoRepartidor;
import com.gardentwelve.model.estructuras.Cola;
import com.gardentwelve.model.estructuras.ListaRepartidores;
import com.gardentwelve.model.estructuras.Pila;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainContent;
    private TrackingPanel trackingPanel;
    private HeaderPanel headerPanel;
    private DashboardPanel dashboardPanel;
    private HistoryPanel historyPanel;
    private ConfigPanel configPanel;

    private Point initialClick;

    public MainFrame() {
        setTitle("GardenTwelve SIGL");
        try {
            java.awt.Image icon = new javax.swing.ImageIcon("logo.png").getImage();
            setIconImage(icon);
        } catch (Exception e) {
            System.err.println("No se pudo cargar el logo.png: " + e.getMessage());
        }
        setSize(1024, 768);
        setMinimumSize(new Dimension(800, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        setLayout(new BorderLayout());

        // Sidebar
        SidebarPanel sidebar = new SidebarPanel(this::navigate);
        add(sidebar, BorderLayout.WEST);

        // Right side (Header + Content)
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setOpaque(false);

        headerPanel = new HeaderPanel();
        rightPanel.add(headerPanel, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setOpaque(false);

        // Mock Data
        Cola mockCola = new Cola();
        mockCola.encolar(new Envio(new Cliente("1712345678", "Juan", "Perez", "0999999999", "juan@test.com"),
                "Quito Norte", 2.5));
        mockCola.encolar(new Envio(new Cliente("1798765432", "Maria", "Gomez", "0988888888", "maria@test.com"),
                "Guayaquil Sur", 1.0));
        mockCola.encolar(new Envio(new Cliente("0912345678", "Carlos", "Ruiz", "0977777777", "carlos@test.com"),
                "Cuenca Centro", 5.0));

        ListaRepartidores mockRepartidores = new ListaRepartidores();
        Repartidor r1 = new Repartidor("1722222222", "Luis", "Mendez", "LIC-001");
        r1.setEstado(EstadoRepartidor.ACTIVO);
        mockRepartidores.registrarRepartidor(r1);
        Repartidor r2 = new Repartidor("1733333333", "Ana", "Torres", "LIC-002");
        r2.setEstado(EstadoRepartidor.INACTIVO);
        mockRepartidores.registrarRepartidor(r2);

        Pila mockPila = new Pila();
        mockPila.apilar(
                new IntentoFallido("TRK-8472001A", "Nadie en casa", "Timbre averiado, no contestaron llamadas."));
        mockPila.apilar(new IntentoFallido("TRK-9002345B", "Dirección incorrecta",
                "La calle especificada no existe en la zona."));

        // Content Panels
        trackingPanel = new TrackingPanel();
        dashboardPanel = new DashboardPanel(mockCola, mockRepartidores);
        historyPanel = new HistoryPanel(mockPila);
        configPanel = new ConfigPanel(mockRepartidores);

        mainContent.add(trackingPanel, "Rastreo Activo");
        mainContent.add(dashboardPanel, "Panel General");
        mainContent.add(historyPanel, "Historial");
        mainContent.add(configPanel, "Configuración");

        rightPanel.add(mainContent, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.CENTER);
    }

    private JPanel createPlaceholderPanel(String text) {
        JPanel p = new JPanel(new java.awt.BorderLayout());
        p.setOpaque(false);
        javax.swing.JLabel l = new javax.swing.JLabel(text, javax.swing.SwingConstants.CENTER);
        l.setFont(GardenTheme.FONT_TITLE);
        l.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        p.add(l, java.awt.BorderLayout.CENTER);
        return p;
    }

    private void navigate(String screenName) {
        cardLayout.show(mainContent, screenName);
    }

    public TrackingPanel getTrackingPanel() {
        return trackingPanel;
    }

    public HeaderPanel getHeaderPanel() {
        return headerPanel;
    }
}
