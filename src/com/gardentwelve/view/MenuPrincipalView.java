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
        System.out.println("\n===== GARDEN TWELVE - PRUEBA =====");
        System.out.println("1. Encolar envio (FIFO)");
        System.out.println("2. Desencolar envio");
        System.out.println("3. Apilar intento fallido (LIFO)");
        System.out.println("4. Desapilar intento fallido");
        System.out.println("5. Registrar paquete (HashMap)");
        System.out.println("6. Buscar paquete por guia");
        System.out.println("7. Registrar cliente (HashMap+ArrayList)");
        System.out.println("8. Buscar cliente por cedula");
        System.out.println("9. Listar todos los clientes");
        System.out.println("0. Salir");
        System.out.print(">> ");
    }

    /** Lee la opción seleccionada por el usuario */
    public int leerOpcion() {
        int op = sc.nextInt();
        sc.nextLine();
        return op;
    }

    /** Muestra un mensaje genérico al usuario */
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
