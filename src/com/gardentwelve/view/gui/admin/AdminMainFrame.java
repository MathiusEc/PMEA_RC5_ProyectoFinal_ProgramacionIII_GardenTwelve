package com.gardentwelve.view.gui.admin;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.view.gui.ConfigPanel;
import com.gardentwelve.view.gui.DashboardPanel;
import com.gardentwelve.view.gui.EnvioPanel;
import com.gardentwelve.view.gui.HistoryPanel;
import com.gardentwelve.view.gui.IntentoPanel;
import com.gardentwelve.view.gui.PaquetePanel;
import com.gardentwelve.view.gui.RepartidorPanel;
import com.gardentwelve.view.gui.RutaPanel;
import com.gardentwelve.view.gui.SidebarPanel;
import com.gardentwelve.view.gui.ClientePanel;
import com.gardentwelve.view.gui.theme.GardenTheme;
import com.gardentwelve.app.Main;
import javax.swing.JButton;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AdminMainFrame extends JFrame {

    private final AppModel model;
    private CardLayout cardLayout;
    private JPanel mainContent;
    private JLabel lblGuardado;

    private DashboardPanel dashboardPanel;
    private EnvioPanel envioPanel;
    private ClientePanel clientePanel;
    private RepartidorPanel repartidorPanel;
    private PaquetePanel paquetePanel;
    private IntentoPanel intentoPanel;
    private HistoryPanel historyPanel;
    private ConfigPanel configPanel;
    private AdminMapPanel adminMapPanel;
    private UsuarioPanel usuarioPanel;
    private VerificacionLegalPanel verificacionLegalPanel;
    private FlotaPanel flotaPanel;
    private RutaPanel rutaPanel;

    public AdminMainFrame(AppModel model) {
        this.model = model;
        setTitle("GardenTwelve SIGL - Panel de Administracion");
        try {
            java.awt.Image icon = new javax.swing.ImageIcon("logo.png").getImage();
            setIconImage(icon);
        } catch (Exception e) {
            System.err.println("No se pudo cargar el logo.png: " + e.getMessage());
        }
        setSize(1280, 800);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                model.guardarCSV();
                dispose();
                System.exit(0);
            }
        });
        setLocationRelativeTo(null);
        getContentPane().setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel(this::navigate, obtenerOpcionesMenu());
        add(sidebar, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setOpaque(false);

        rightPanel.add(createHeader(), BorderLayout.NORTH);

        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setOpaque(false);

        dashboardPanel = new DashboardPanel(model);
        envioPanel = new EnvioPanel(model);
        clientePanel = new ClientePanel(model);
        repartidorPanel = new RepartidorPanel(model);
        paquetePanel = new PaquetePanel(model);
        intentoPanel = new IntentoPanel(model);
        historyPanel = new HistoryPanel(model);
        configPanel = new ConfigPanel(model);
        adminMapPanel = new AdminMapPanel(model);
        usuarioPanel = new UsuarioPanel(model);
        verificacionLegalPanel = new VerificacionLegalPanel(model);
        flotaPanel = new FlotaPanel(model);
        rutaPanel = new RutaPanel(model);

        envioPanel.setOnSave(this::guardarDatos);
        clientePanel.setOnSave(this::guardarDatos);
        repartidorPanel.setOnSave(this::guardarDatos);
        paquetePanel.setOnSave(this::guardarDatos);
        intentoPanel.setOnSave(this::guardarDatos);
        usuarioPanel.setOnSave(this::guardarDatos);

        mainContent.add(dashboardPanel, "Dashboard");
        mainContent.add(envioPanel, "Envios");
        mainContent.add(clientePanel, "Clientes");
        mainContent.add(repartidorPanel, "Repartidores");
        mainContent.add(paquetePanel, "Paquetes");
        mainContent.add(intentoPanel, "Intentos Fallidos");
        mainContent.add(historyPanel, "Historial");
        mainContent.add(configPanel, "Configuracion");
        mainContent.add(adminMapPanel, "Rastreo Selectivo");
        mainContent.add(usuarioPanel, "Usuarios");
        mainContent.add(verificacionLegalPanel, "Verificacion Legal");
        mainContent.add(flotaPanel, "Flota Vehicular");
        mainContent.add(rutaPanel, "Rutas DMQ");

        rightPanel.add(mainContent, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.CENTER);

        navigate("Dashboard");

        // Iniciar simulación de rastreo
        adminMapPanel.startSimulation();
    }

    private String[] obtenerOpcionesMenu() {
        return new String[]{
                "Dashboard",
                "Envios",
                "Clientes",
                "Repartidores",
                "Paquetes",
                "Intentos Fallidos",
                "Historial",
                "Rastreo Selectivo",
                "Rutas DMQ",
                "Usuarios",
                "Verificacion Legal",
                "Flota Vehicular",
                "Configuracion"
        };
    }

    private JPanel createHeader() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        headerPanel.setPreferredSize(new Dimension(0, 70));
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, GardenTheme.COLOR_FONDO_TARJETAS),
                BorderFactory.createEmptyBorder(15, 30, 15, 30)
        ));

        JLabel titleLabel = new JLabel("Panel de Administracion");
        titleLabel.setFont(GardenTheme.FONT_TITLE);
        titleLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setOpaque(false);

        lblGuardado = new JLabel("");
        lblGuardado.setFont(GardenTheme.FONT_REGULAR);
        lblGuardado.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        lblGuardado.setVisible(false);

        JLabel rolLabel = new JLabel("ADMIN");
        rolLabel.setFont(GardenTheme.FONT_BOLD);
        rolLabel.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        rolLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GardenTheme.COLOR_VERDE_PRIMARIO),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));

        JButton btnCerrarSesion = new JButton("Cerrar Sesion");
        btnCerrarSesion.setBackground(GardenTheme.COLOR_ALERTA);
        btnCerrarSesion.setForeground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        btnCerrarSesion.setFont(GardenTheme.FONT_BOLD);
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        btnCerrarSesion.addActionListener(e -> {
            model.guardarCSV();
            dispose();
            Main.mostrarLogin(model);
        });

        rightPanel.add(lblGuardado);
        rightPanel.add(btnCerrarSesion);
        rightPanel.add(rolLabel);
        headerPanel.add(rightPanel, BorderLayout.EAST);

        return headerPanel;
    }

    private void navigate(String screenName) {
        cardLayout.show(mainContent, screenName);
    }

    public void refrescarPaneles() {
        dashboardPanel.actualizarTablas();
        envioPanel.actualizarTabla();
        clientePanel.actualizarTabla();
        repartidorPanel.actualizarTabla();
        paquetePanel.actualizarTabla();
        intentoPanel.actualizarTabla();
        historyPanel.actualizarTablas();
        adminMapPanel.actualizarSelector();
        usuarioPanel.actualizarTabla();
        verificacionLegalPanel.actualizarTabla();
        flotaPanel.actualizarTabla();
        guardarDatos();
    }

    public void guardarDatos() {
        model.guardarCSV();
        lblGuardado.setText("\u2713 Guardado");
        lblGuardado.setVisible(true);
        javax.swing.Timer timer = new javax.swing.Timer(2000, e -> lblGuardado.setVisible(false));
        timer.setRepeats(false);
        timer.start();
    }

    public AdminMapPanel getAdminMapPanel() {
        return adminMapPanel;
    }
}
