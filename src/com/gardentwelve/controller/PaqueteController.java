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

    /**
     * Solicita todos los datos del paquete al usuario,
     * lo valida y lo registra en el mapa (HashMap).
     */
    public void registrarPaquete() {
        String guia = vista.pedirCodigoGuia();
        String descripcion = vista.pedirDescripcion();
        double peso;
        try {
            peso = vista.pedirPeso();
        } catch (Exception e) {
            vista.mostrarError("El peso ingresado no es válido.");
            return;
        }
        String tipoManejo = vista.pedirTipoManejo();

        Paquete paquete = new Paquete(guia, descripcion, peso, tipoManejo);

        try {
            paquete.validar();
            mapa.registrar(guia, paquete);
            vista.mostrarPaqueteRegistrado(guia);
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    /** Solicita código de guía al usuario y busca el paquete correspondiente */
    public void buscarPaquete() {
        String guia = vista.pedirCodigoGuia();
        Paquete paquete = mapa.buscar(guia);
        if (paquete != null) {
            vista.mostrarPaqueteEncontrado(
                    paquete.getCodigoGuia(),
                    paquete.getDescripcion(),
                    paquete.getPeso(),
                    paquete.getTipoManejo()
            );
        } else {
            vista.mostrarPaqueteNoEncontrado();
        }
    }
}
