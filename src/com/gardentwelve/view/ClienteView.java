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

    /** Muestra la información de un cliente encontrado */
    public void mostrarCliente(String nombre, String apellido) {
        System.out.println("Cliente: " + nombre + " " + apellido);
    }

    /** Muestra un listado de clientes (cédula - nombre) */
    public void mostrarListaClientes(List<String[]> clientes) {
        System.out.println("Clientes:");
        for (String[] datos : clientes) {
            System.out.println("  " + datos[0] + " - " + datos[1]);
        }
    }

    /** Muestra mensaje de cliente no encontrado */
    public void mostrarClienteNoEncontrado() {
        System.out.println("No encontrado");
    }

    /** Muestra confirmación de registro exitoso */
    public void mostrarClienteRegistrado() {
        System.out.println("Cliente registrado");
    }
}
