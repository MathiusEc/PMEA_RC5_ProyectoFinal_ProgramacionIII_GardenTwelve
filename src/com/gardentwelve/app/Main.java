package com.gardentwelve.app;

import com.gardentwelve.controller.ClienteController;
import com.gardentwelve.controller.EnvioController;
import com.gardentwelve.controller.GUIController;
import com.gardentwelve.controller.PaqueteController;
import com.gardentwelve.controller.RepartidorController;
import com.gardentwelve.model.estructuras.Cola;
import com.gardentwelve.model.estructuras.ListaClientes;
import com.gardentwelve.model.estructuras.ListaRepartidores;
import com.gardentwelve.model.estructuras.Mapa;
import com.gardentwelve.model.estructuras.Pila;
import com.gardentwelve.view.ClienteView;
import com.gardentwelve.view.EnvioView;
import com.gardentwelve.view.MenuPrincipalView;
import com.gardentwelve.view.PaqueteView;
import com.gardentwelve.view.RepartidorView;

import java.util.Scanner;

/**
 * Punto de entrada de la aplicación.
 * Decide el modo de ejecución (GUI o CLI) según los argumentos.
 */
public class Main {
    public static void main(String[] args) {
        boolean useCli = false;
        for (String arg : args) {
            if ("--cli".equals(arg)) {
                useCli = true;
                break;
            }
        }

        if (!useCli) {
            // Lanzar modo Gráfico (GUI)
            GUIController guiCtrl = new GUIController();
            guiCtrl.start();
        } else {
            // Lanzar modo Consola (CLI)
            iniciarCLI();
        }
    }

    private static void iniciarCLI() {
        Scanner sc = new Scanner(System.in);

        // --- Model ---
        Cola cola = new Cola();
        Pila pila = new Pila();
        Mapa mapa = new Mapa();
        ListaClientes listaClientes = new ListaClientes();
        ListaRepartidores listaRepartidores = new ListaRepartidores();

        // --- Views ---
        MenuPrincipalView menuView = new MenuPrincipalView(sc);
        EnvioView envioView = new EnvioView(sc);
        ClienteView clienteView = new ClienteView(sc);
        PaqueteView paqueteView = new PaqueteView(sc);
        RepartidorView repartidorView = new RepartidorView(sc);

        // --- Controllers ---
        EnvioController envioCtrl = new EnvioController(cola, pila, listaClientes, envioView);
        ClienteController clienteCtrl = new ClienteController(listaClientes, clienteView);
        PaqueteController paqueteCtrl = new PaqueteController(mapa, paqueteView);
        RepartidorController repartidorCtrl = new RepartidorController(listaRepartidores, repartidorView);

        // --- Bucle principal ---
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
                case 0  -> { return; }
                default -> menuView.mostrarMensaje("[!] Opción no válida. Intente de nuevo.");
            }
        }
    }
}

