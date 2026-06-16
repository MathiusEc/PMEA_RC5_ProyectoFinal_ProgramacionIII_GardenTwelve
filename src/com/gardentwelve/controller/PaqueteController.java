package com.gardentwelve.controller;

import com.gardentwelve.model.Paquete;
import com.gardentwelve.model.estructuras.Mapa;
import com.gardentwelve.view.PaqueteView;

/**
 * Controlador que orquesta las operaciones sobre paquetes (Mapa/HashMap).
 * Recibe acciones desde la View, opera sobre el Model, y devuelve
 * resultados a la View. No accede a System.out ni Scanner directamente.
 */
public class PaqueteController {
    private final Mapa mapa;
    private final PaqueteView vista;

    public PaqueteController(Mapa mapa, PaqueteView vista) {
        this.mapa = mapa;
        this.vista = vista;
    }

    /** Solicita datos al usuario, crea un paquete y lo registra en el mapa */
    public void registrarPaquete() {
        String guia = vista.pedirCodigoGuia();
        mapa.registrar(guia, new Paquete(guia, "Test", 2.0, "Normal"));
        vista.mostrarPaqueteRegistrado();
    }

    /** Solicita código de guía al usuario y busca el paquete correspondiente */
    public void buscarPaquete() {
        String guia = vista.pedirCodigoGuia();
        Paquete paquete = mapa.buscar(guia);
        if (paquete != null) {
            vista.mostrarPaqueteEncontrado(paquete.getDescripcion());
        } else {
            vista.mostrarPaqueteNoEncontrado();
        }
    }
}
