package com.gardentwelve.view;

import java.util.List;
import java.util.Scanner;

/**
 * Vista responsable de la presentación y recolección de datos
 * relacionados con repartidores (ListaRepartidores).
 * No contiene lógica de negocio.
 */
public class RepartidorView {
    private final Scanner sc;

    public RepartidorView(Scanner sc) {
        this.sc = sc;
    }

    /** Solicita la cédula del repartidor */
    public String pedirCedula() {
        System.out.print("Cédula del repartidor: ");
        return sc.nextLine();
    }

    /** Solicita el nombre del repartidor */
    public String pedirNombre() {
        System.out.print("Nombre: ");
        return sc.nextLine();
    }

    /** Solicita el apellido del repartidor */
    public String pedirApellido() {
        System.out.print("Apellido: ");
        return sc.nextLine();
    }

    /** Solicita el número de licencia del repartidor */
    public String pedirLicencia() {
        System.out.print("Número de licencia: ");
        return sc.nextLine();
    }

    /** Solicita el nuevo estado del repartidor */
    public String pedirNuevoEstado() {
        System.out.println("Seleccione nuevo estado:");
        System.out.println("  1. Activo");
        System.out.println("  2. Suspendido");
        System.out.println("  3. Inactivo");
        System.out.print(">> ");
        return sc.nextLine();
    }

    /** Muestra la información completa de un repartidor */
    public void mostrarRepartidor(String cedula, String nombre, String apellido,
                                   String licencia, String estado) {
        System.out.println("\n--- Datos del Repartidor ---");
        System.out.println("  Cédula:   " + cedula);
        System.out.println("  Nombre:   " + nombre + " " + apellido);
        System.out.println("  Licencia: " + licencia);
        System.out.println("  Estado:   " + estado);
    }

    /** Muestra un listado de repartidores */
    public void mostrarListaRepartidores(List<String[]> repartidores) {
        if (repartidores.isEmpty()) {
            System.out.println("No hay repartidores registrados.");
            return;
        }
        System.out.println("\n--- Lista de Repartidores ---");
        for (String[] datos : repartidores) {
            System.out.println("  " + datos[0] + " - " + datos[1] + " [" + datos[2] + "]");
        }
        System.out.println("Total: " + repartidores.size() + " repartidor(es).");
    }

    /** Muestra mensaje de repartidor no encontrado */
    public void mostrarRepartidorNoEncontrado() {
        System.out.println("[!] Repartidor no encontrado.");
    }

    /** Muestra confirmación de registro exitoso */
    public void mostrarRepartidorRegistrado() {
        System.out.println("[✓] Repartidor registrado exitosamente.");
    }

    /** Muestra confirmación de cambio de estado */
    public void mostrarEstadoActualizado(String nombre, String nuevoEstado) {
        System.out.println("[✓] Estado de " + nombre + " actualizado a: " + nuevoEstado);
    }

    /** Muestra un mensaje de error */
    public void mostrarError(String mensaje) {
        System.out.println("[ERROR] " + mensaje);
    }
}
