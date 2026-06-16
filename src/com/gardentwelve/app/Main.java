package com.gardentwelve.app;

import com.gardentwelve.controller.ClienteController;
import com.gardentwelve.controller.EnvioController;
import com.gardentwelve.controller.PaqueteController;
import com.gardentwelve.model.estructuras.Cola;
import com.gardentwelve.model.estructuras.ListaClientes;
import com.gardentwelve.model.estructuras.Mapa;
import com.gardentwelve.model.estructuras.Pila;
import com.gardentwelve.view.ClienteView;
import com.gardentwelve.view.EnvioView;
import com.gardentwelve.view.MenuPrincipalView;
import com.gardentwelve.view.PaqueteView;

import java.util.Scanner;

/**
 * Punto de entrada de la aplicación.
 * Solo se encarga de:
 * 1. Instanciar las estructuras del Model.
 * 2. Instanciar las Views.
 * 3. Instanciar los Controllers inyectándoles sus dependencias.
 * 4. Ejecutar el bucle principal delegando al controller correcto.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Model ---
        Cola cola = new Cola();
        Pila pila = new Pila();
        Mapa mapa = new Mapa();
        ListaClientes listaClientes = new ListaClientes();

        // --- Views ---
        MenuPrincipalView menuView = new MenuPrincipalView(sc);
        EnvioView envioView = new EnvioView(sc);
        ClienteView clienteView = new ClienteView(sc);
        PaqueteView paqueteView = new PaqueteView(sc);

        // --- Controllers ---
        EnvioController envioCtrl = new EnvioController(cola, pila, envioView);
        ClienteController clienteCtrl = new ClienteController(listaClientes, clienteView);
        PaqueteController paqueteCtrl = new PaqueteController(mapa, paqueteView);

        // --- Bucle principal ---
        while (true) {
            menuView.mostrarMenu();
            int opcion = menuView.leerOpcion();

            switch (opcion) {
                case 1 -> envioCtrl.encolarEnvio();
                case 2 -> envioCtrl.desencolarEnvio();
                case 3 -> envioCtrl.apilarIntentoFallido();
                case 4 -> envioCtrl.desapilarIntentoFallido();
                case 5 -> paqueteCtrl.registrarPaquete();
                case 6 -> paqueteCtrl.buscarPaquete();
                case 7 -> clienteCtrl.registrarCliente();
                case 8 -> clienteCtrl.buscarCliente();
                case 9 -> clienteCtrl.listarClientes();
                case 0 -> { return; }
                default -> menuView.mostrarMensaje("Opcion no valida");
            }
        }
    }
}
