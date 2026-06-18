package com.gardentwelve.view;

import java.util.Scanner;

/**
 * Vista responsable de la presentación y recolección de datos
 * relacionados con paquetes (Mapa).
 * No contiene lógica de negocio.
 */
public class PaqueteView {
    private final Scanner sc;

    public PaqueteView(Scanner sc) {
        this.sc = sc;
    }

    /** Solicita el código de guía del paquete */
    public String pedirCodigoGuia() {
        System.out.print("Código de guía: ");
        return sc.nextLine();
    }

    /** Solicita la descripción del paquete */
    public String pedirDescripcion() {
        System.out.print("Descripción del paquete: ");
        return sc.nextLine();
    }

    /** Solicita el peso del paquete */
    public double pedirPeso() {
        System.out.print("Peso (kg): ");
        double peso = sc.nextDouble();
        sc.nextLine();
        return peso;
    }

    /** Solicita el tipo de manejo del paquete */
    public String pedirTipoManejo() {
        System.out.println("Tipo de manejo:");
        System.out.println("  1. Normal");
        System.out.println("  2. Frágil");
        System.out.println("  3. Prioridad");
        System.out.print(">> ");
        String opcion = sc.nextLine();
        return switch (opcion) {
            case "2" -> "Frágil";
            case "3" -> "Prioridad";
            default -> "Normal";
        };
    }

    /** Muestra un paquete encontrado con todos sus datos */
    public void mostrarPaqueteEncontrado(String codigoGuia, String descripcion, double peso, String tipoManejo) {
        System.out.println("\n--- Datos del Paquete ---");
        System.out.println("  Guía:        " + codigoGuia);
        System.out.println("  Descripción: " + descripcion);
        System.out.println("  Peso:        " + peso + " kg");
        System.out.println("  Manejo:      " + tipoManejo);
    }

    /** Muestra mensaje de paquete no encontrado */
    public void mostrarPaqueteNoEncontrado() {
        System.out.println("[!] Paquete no encontrado.");
    }

    /** Muestra confirmación de paquete registrado */
    public void mostrarPaqueteRegistrado(String codigoGuia) {
        System.out.println("[✓] Paquete '" + codigoGuia + "' registrado exitosamente.");
    }

    /** Muestra un mensaje de error */
    public void mostrarError(String mensaje) {
        System.out.println("[ERROR] " + mensaje);
    }
}
