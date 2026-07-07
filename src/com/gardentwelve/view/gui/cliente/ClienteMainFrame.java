package com.gardentwelve.view.gui.cliente;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.Usuario;
import com.gardentwelve.view.gui.SidebarPanel;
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
import java.util.List;

public class ClienteMainFrame extends JFrame {

    private final AppModel model;
    private final Usuario usuario;
    private final Cliente cliente;
    private CardLayout cardLayout;
    private JPanel mainContent;
    private JLabel lblGuardado;

    private ClienteTrackingPanel trackingPanel;
    private ClienteHistorialPanel historialPanel;
    private ClienteRecompensaPanel recompensaPanel;
    private ClienteNotificacionPanel notificacionPanel;

    public ClienteMainFrame(AppModel model, Usuario usuario) {
        this.model = model;
        this.usuario = usuario;
        this.cliente = model.getListaClientes().buscarPorCedula(usuario.getCedulaAsociada());

        setTitle("GardenTwelve SIGL - Mi Cuenta");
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

        trackingPanel = new ClienteTrackingPanel(model, cliente);
        historialPanel = new ClienteHistorialPanel(model, cliente);
        recompensaPanel = new ClienteRecompensaPanel(model, cliente);
        notificacionPanel = new ClienteNotificacionPanel(model, cliente);

        mainContent.add(trackingPanel, "Mi Paquete");
        mainContent.add(historialPanel, "Historial");
        mainContent.add(recompensaPanel, "Recompensas");
        mainContent.add(notificacionPanel, "Notificaciones");

        rightPanel.add(mainContent, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.CENTER);

        navigate("Mi Paquete");

        // Iniciar simulación de rastreo
        trackingPanel.startSimulation();

        // Mostrar notificaciones pendientes
        boolean hayCambios = false;
        if (cliente != null) {
            for (com.gardentwelve.model.Notificacion n : model.getListaNotificaciones().obtenerTodas()) {
                if (n.getClienteCedula().equals(cliente.getCedula()) && !n.isLeido()) {
                    javax.swing.JOptionPane.showMessageDialog(ClienteMainFrame.this,
                            n.getMensaje(),
                            "Notificación Pendiente: " + n.getCodigoGuia(),
                            javax.swing.JOptionPane.INFORMATION_MESSAGE);
                    n.setLeido(true);
                    hayCambios = true;
                }
            }
        }
        if (hayCambios) {
            model.guardarCSV();
            refrescarPaneles();
        }

        // Suscribirse a nuevas notificaciones
        model.getListaNotificaciones().agregarListener(n -> {
            if (cliente != null && n.getClienteCedula().equals(cliente.getCedula())) {
                javax.swing.SwingUtilities.invokeLater(() -> {
                    javax.swing.JOptionPane.showMessageDialog(ClienteMainFrame.this,
                            n.getMensaje(),
                            "Notificación: " + n.getCodigoGuia(),
                            javax.swing.JOptionPane.INFORMATION_MESSAGE);
                    n.setLeido(true);
                    model.guardarCSV();
                    refrescarPaneles();
                });
            }
        });
    }

    private String[] obtenerOpcionesMenu() {
        return new String[]{
                "Mi Paquete",
                "Historial",
                "Recompensas",
                "Notificaciones"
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

        JLabel titleLabel = new JLabel("Mi Cuenta");
        titleLabel.setFont(GardenTheme.FONT_TITLE);
        titleLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setOpaque(false);

        lblGuardado = new JLabel("");
        lblGuardado.setFont(GardenTheme.FONT_REGULAR);
        lblGuardado.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        lblGuardado.setVisible(false);

        String nombreCliente = cliente != null
                ? cliente.getNombre() + " " + cliente.getApellido()
                : usuario.getUsername();

        JLabel clienteLabel = new JLabel(nombreCliente);
        clienteLabel.setFont(GardenTheme.FONT_BOLD);
        clienteLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        JLabel rolLabel = new JLabel("CLIENTE");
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
        rightPanel.add(clienteLabel);
        rightPanel.add(btnCerrarSesion);
        rightPanel.add(rolLabel);
        headerPanel.add(rightPanel, BorderLayout.EAST);

        return headerPanel;
    }

    private void navigate(String screenName) {
        cardLayout.show(mainContent, screenName);
    }

    public void refrescarPaneles() {
        trackingPanel.actualizar();
        historialPanel.actualizar();
        recompensaPanel.actualizar();
        notificacionPanel.actualizar();
    }

    public void guardarDatos() {
        model.guardarCSV();
        lblGuardado.setText("\u2713 Guardado");
        lblGuardado.setVisible(true);
        javax.swing.Timer timer = new javax.swing.Timer(2000, e -> lblGuardado.setVisible(false));
        timer.setRepeats(false);
        timer.start();
    }
}
