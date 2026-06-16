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

    /** Solicita el destino del envío al usuario */
    public String pedirDestino() {
        System.out.print("Destino: ");
        return sc.nextLine();
    }

    /** Solicita el motivo de un intento fallido */
    public String pedirMotivoFallo() {
        System.out.print("Motivo: ");
        return sc.nextLine();
    }

    /** Muestra confirmación de envío encolado */
    public void mostrarEnvioEncolado(String codigoGuia, String destino) {
        System.out.println("Encolado: " + codigoGuia + " -> " + destino);
    }

    /** Muestra confirmación de envío desencolado */
    public void mostrarEnvioDesencolado(String codigoGuia) {
        System.out.println("Desencolado: " + codigoGuia);
    }

    /** Muestra confirmación de intento fallido apilado */
    public void mostrarIntentoApilado(String motivo) {
        System.out.println("Apilado: " + motivo);
    }

    /** Muestra confirmación de intento fallido desapilado */
    public void mostrarIntentoDesapilado(String motivo) {
        System.out.println("Desapilado: " + motivo);
    }

    /** Muestra mensaje de cola vacía */
    public void mostrarColaVacia() {
        System.out.println("Cola vacia");
    }

    /** Muestra mensaje de pila vacía */
    public void mostrarPilaVacia() {
        System.out.println("Pila vacia");
    }
}
