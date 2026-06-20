package com.gardentwelve.view;

import java.util.Scanner;

/**
 * Vista del menú principal de la aplicación.
 * Coordina la navegación entre las distintas opciones del sistema.
 * No contiene lógica de negocio.
 */
public class MenuPrincipalView {
    private final Scanner sc;

    public MenuPrincipalView(Scanner sc) {
        this.sc = sc;
    }

    /** Imprime el menú principal con todas las opciones disponibles */
    public void mostrarMenu() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║     GARDEN TWELVE - SIGL v1.0              ║");
        System.out.println("║     Sistema Integrado de Gestión Logística  ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║  --- Gestión de Envíos (Cola FIFO) ---     ║");
        System.out.println("║  1. Encolar envío                          ║");
        System.out.println("║  2. Despachar envío (desencolar)           ║");
        System.out.println("║  --- Intentos Fallidos (Pila LIFO) ---     ║");
        System.out.println("║  3. Registrar intento fallido              ║");
        System.out.println("║  4. Consultar último intento fallido       ║");
        System.out.println("║  --- Gestión de Paquetes (HashMap) ---     ║");
        System.out.println("║  5. Registrar paquete                      ║");
        System.out.println("║  6. Buscar paquete por guía                ║");
        System.out.println("║  --- Gestión de Clientes ---               ║");
        System.out.println("║  7. Registrar cliente                      ║");
        System.out.println("║  8. Buscar cliente por cédula              ║");
        System.out.println("║  9. Listar todos los clientes              ║");
        System.out.println("║  --- Gestión de Repartidores ---           ║");
        System.out.println("║  10. Registrar repartidor                  ║");
        System.out.println("║  11. Buscar repartidor por cédula          ║");
        System.out.println("║  12. Listar todos los repartidores         ║");
        System.out.println("║  13. Cambiar estado de repartidor          ║");
        System.out.println("║  --- Sistema ---                           ║");
        System.out.println("║   0. Salir                                 ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.print(">> ");
    }

    /** Lee la opción seleccionada por el usuario */
    public int leerOpcion() {
        try {
            int op = sc.nextInt();
            sc.nextLine();
            return op;
        } catch (Exception e) {
            sc.nextLine();
            return -1;
        }
    }

    /** Muestra un mensaje genérico al usuario */
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
