package com.gardentwelve.app;

import com.gardentwelve.controller.ClienteController;
import com.gardentwelve.controller.EnvioController;
import com.gardentwelve.controller.PaqueteController;
import com.gardentwelve.controller.RepartidorController;
import com.gardentwelve.model.Rol;
import com.gardentwelve.model.Usuario;
import com.gardentwelve.view.ClienteView;
import com.gardentwelve.view.EnvioView;
import com.gardentwelve.view.MenuPrincipalView;
import com.gardentwelve.view.PaqueteView;
import com.gardentwelve.view.RepartidorView;
import com.gardentwelve.view.gui.LoginPanel;
import com.gardentwelve.view.gui.admin.AdminMainFrame;
import com.gardentwelve.view.gui.cliente.ClienteMainFrame;
import com.gardentwelve.view.gui.repartidor.RepartidorMainFrame;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.Dimension;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean useCli = false;
        boolean useDemo = false;
        for (String arg : args) {
            if ("--cli".equals(arg)) {
                useCli = true;
            }
            if ("--demo".equals(arg)) {
                useDemo = true;
            }
        }

        AppModel model = new AppModel();

        if (useCli) {
            model.cargarCSV();
            iniciarCLI(model);
            return;
        }

        model.cargarDemo();
        if (!useDemo) {
            model.cargarCSV();
        }

        SwingUtilities.invokeLater(() -> mostrarLogin(model));
    }

    public static void mostrarLogin(AppModel model) {
        JFrame loginFrame = new JFrame("GardenTwelve SIGL - Login");
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setSize(new Dimension(600, 500));
        loginFrame.setMinimumSize(new Dimension(500, 400));
        loginFrame.setLocationRelativeTo(null);
        loginFrame.getContentPane().setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);

        try {
            java.awt.Image icon = new javax.swing.ImageIcon("logo.png").getImage();
            loginFrame.setIconImage(icon);
        } catch (Exception e) {
            System.err.println("No se pudo cargar el logo.png: " + e.getMessage());
        }

        LoginPanel loginPanel = new LoginPanel(model, (usuario) -> {
            loginFrame.dispose();
            abrirAppPorRol(model, usuario);
        });

        loginFrame.add(loginPanel);
        loginFrame.setVisible(true);
    }

    private static void abrirAppPorRol(AppModel model, Usuario usuario) {
        SwingUtilities.invokeLater(() -> {
            switch (usuario.getRol()) {
                case ADMIN -> {
                    AdminMainFrame adminFrame = new AdminMainFrame(model);
                    adminFrame.setVisible(true);
                }
                case CLIENTE -> {
                    ClienteMainFrame clienteFrame = new ClienteMainFrame(model, usuario);
                    clienteFrame.setVisible(true);
                }
                case REPARTIDOR -> {
                    RepartidorMainFrame repartidorFrame = new RepartidorMainFrame(model, usuario);
                    repartidorFrame.setVisible(true);
                }
            }
        });
    }

    private static void iniciarCLI(AppModel model) {
        Scanner sc = new Scanner(System.in);

        MenuPrincipalView menuView = new MenuPrincipalView(sc);
        EnvioView envioView = new EnvioView(sc);
        ClienteView clienteView = new ClienteView(sc);
        PaqueteView paqueteView = new PaqueteView(sc);
        RepartidorView repartidorView = new RepartidorView(sc);

        EnvioController envioCtrl = new EnvioController(
                model.getCola(), model.getPila(), model.getListaClientes(), envioView);
        ClienteController clienteCtrl = new ClienteController(model.getListaClientes(), clienteView);
        PaqueteController paqueteCtrl = new PaqueteController(model.getMapa(), paqueteView);
        RepartidorController repartidorCtrl = new RepartidorController(model.getListaRepartidores(), repartidorView);

        while (true) {
            menuView.mostrarMenu();
            int opcion = menuView.leerOpcion();

            switch (opcion) {
                case 1  -> envioCtrl.encolarEnvio();
                case 2  -> envioCtrl.desencolarEnvio();
                case 3  -> envioCtrl.apilarIntentoFallido();
                case 4  -> envioCtrl.desapilarIntentoFallido();
                case 5  -> paqueteCtrl.registrarPaquete();
                case 6  -> paqueteCtrl.buscarPaquete();
                case 7  -> clienteCtrl.registrarCliente();
                case 8  -> clienteCtrl.buscarCliente();
                case 9  -> clienteCtrl.listarClientes();
                case 10 -> repartidorCtrl.registrarRepartidor();
                case 11 -> repartidorCtrl.buscarRepartidor();
                case 12 -> repartidorCtrl.listarRepartidores();
                case 13 -> repartidorCtrl.cambiarEstadoRepartidor();
                case 0  -> {
                    model.guardarCSV();
                    System.out.println("Datos guardados. Hasta luego!");
                    return;
                }
                default -> menuView.mostrarMensaje("[!] Opcion no valida. Intente de nuevo.");
            }
        }
    }
}
