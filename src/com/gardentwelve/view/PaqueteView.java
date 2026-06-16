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
        System.out.print("Codigo guia: ");
        return sc.nextLine();
    }

    /** Muestra un paquete encontrado */
    public void mostrarPaqueteEncontrado(String descripcion) {
        System.out.println("Encontrado: " + descripcion);
    }

    /** Muestra mensaje de paquete no encontrado */
    public void mostrarPaqueteNoEncontrado() {
        System.out.println("No existe");
    }

    /** Muestra confirmación de paquete registrado */
    public void mostrarPaqueteRegistrado() {
        System.out.println("Paquete registrado");
    }
}
