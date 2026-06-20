package com.gardentwelve.view;

import java.util.List;
import java.util.Scanner;

/**
 * Vista responsable de la presentación y recolección de datos
 * relacionados con clientes (ListaClientes).
 * No contiene lógica de negocio.
 */
public class ClienteView {
    private final Scanner sc;

    public ClienteView(Scanner sc) {
        this.sc = sc;
    }

    /** Solicita la cédula del cliente */
    public String pedirCedula() {
        System.out.print("Cedula: ");
        return sc.nextLine();
    }

    /** Solicita el nombre del cliente */
    public String pedirNombre() {
        System.out.print("Nombre: ");
        return sc.nextLine();
    }

    /** Solicita el apellido del cliente */
    public String pedirApellido() {
        System.out.print("Apellido: ");
        return sc.nextLine();
    }

    /** Solicita el email del cliente */
    public String pedirEmail() {
        System.out.print("Email: ");
        return sc.nextLine();
    }

    /** Solicita el teléfono del cliente */
    public String pedirTelefono() {
        System.out.print("Teléfono: ");
        return sc.nextLine();
    }

    /** Muestra la información completa de un cliente encontrado */
    public void mostrarCliente(String cedula, String nombre, String apellido, String email, String telefono) {
        System.out.println("\n--- Datos del Cliente ---");
        System.out.println("  Cédula:   " + cedula);
        System.out.println("  Nombre:   " + nombre + " " + apellido);
        System.out.println("  Email:    " + email);
        System.out.println("  Teléfono: " + telefono);
    }

    /** Muestra un listado de clientes (cédula - nombre completo) */
    public void mostrarListaClientes(List<String[]> clientes) {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        System.out.println("\n--- Lista de Clientes ---");
        for (String[] datos : clientes) {
            System.out.println("  " + datos[0] + " - " + datos[1]);
        }
        System.out.println("Total: " + clientes.size() + " cliente(s).");
    }

    /** Muestra mensaje de cliente no encontrado */
    public void mostrarClienteNoEncontrado() {
        System.out.println("[!] Cliente no encontrado.");
    }

    /** Muestra confirmación de registro exitoso */
    public void mostrarClienteRegistrado() {
        System.out.println("[✓] Cliente registrado exitosamente.");
    }

    /** Muestra un mensaje de error */
    public void mostrarError(String mensaje) {
        System.out.println("[ERROR] " + mensaje);
    }
}
