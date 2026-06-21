package com.gardentwelve.view;

import java.util.Scanner;

/**
 * Vista responsable de la presentación y recolección de datos
 * relacionados con envíos (Cola) e intentos fallidos (Pila).
 * No contiene lógica de negocio.
 */
public class EnvioView {
    private final Scanner sc;

    public EnvioView(Scanner sc) {
        this.sc = sc;
    }

    /** Solicita la parroquia de destino del DMQ */
    public String pedirParroquia() {
        System.out.print("Parroquia destino (DMQ): ");
        return sc.nextLine();
    }

    /** Solicita un punto de referencia opcional */
    public String pedirReferencia() {
        System.out.print("Punto de referencia (opcional): ");
        return sc.nextLine();
    }

    /** Solicita la cédula del cliente para vincular el envío */
    public String pedirCedulaCliente() {
        System.out.print("Cédula del cliente: ");
        return sc.nextLine();
    }

    /** Solicita el peso del paquete */
    public double pedirPeso() {
        System.out.print("Peso (kg): ");
        double peso = sc.nextDouble();
        sc.nextLine();
        return peso;
    }

    /** Solicita el código de guía del envío */
    public String pedirCodigoGuia() {
        System.out.print("Código de guía del envío: ");
        return sc.nextLine();
    }

    /** Solicita el motivo de un intento fallido */
    public String pedirMotivoFallo() {
        System.out.print("Motivo del fallo: ");
        return sc.nextLine();
    }

    /** Solicita notas adicionales para el intento fallido */
    public String pedirNotasFallo() {
        System.out.print("Notas adicionales: ");
        return sc.nextLine();
    }

    /** Muestra confirmación de envío encolado */
    public void mostrarEnvioEncolado(String codigoGuia, String destino, String nombreCliente) {
        System.out.println("[✓] Envío encolado exitosamente:");
        System.out.println("  Guía:    " + codigoGuia);
        System.out.println("  Destino: " + destino);
        System.out.println("  Cliente: " + nombreCliente);
    }

    /** Muestra confirmación de envío desencolado */
    public void mostrarEnvioDesencolado(String codigoGuia, String destino, String estado) {
        System.out.println("[✓] Envío despachado:");
        System.out.println("  Guía:   " + codigoGuia);
        System.out.println("  Destino: " + destino);
        System.out.println("  Estado:  " + estado);
    }

    /** Muestra confirmación de intento fallido apilado */
    public void mostrarIntentoApilado(String codigoGuia, String motivo) {
        System.out.println("[✓] Intento fallido registrado:");
        System.out.println("  Guía:   " + codigoGuia);
        System.out.println("  Motivo: " + motivo);
    }

    /** Muestra confirmación de intento fallido desapilado */
    public void mostrarIntentoDesapilado(String codigoGuia, String motivo, String fecha) {
        System.out.println("[✓] Último intento fallido retirado:");
        System.out.println("  Guía:   " + codigoGuia);
        System.out.println("  Motivo: " + motivo);
        System.out.println("  Fecha:  " + fecha);
    }

    /** Muestra mensaje de cola vacía */
    public void mostrarColaVacia() {
        System.out.println("[!] La cola de despacho está vacía.");
    }

    /** Muestra mensaje de pila vacía */
    public void mostrarPilaVacia() {
        System.out.println("[!] No hay intentos fallidos registrados.");
    }

    /** Muestra mensaje de cliente no encontrado */
    public void mostrarClienteNoEncontrado() {
        System.out.println("[!] Cliente no encontrado. Registre al cliente primero.");
    }

    /** Muestra un mensaje de error */
    public void mostrarError(String mensaje) {
        System.out.println("[ERROR] " + mensaje);
    }
}
