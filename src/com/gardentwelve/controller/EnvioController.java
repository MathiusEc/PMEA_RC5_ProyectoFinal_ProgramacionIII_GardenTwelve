package com.gardentwelve.controller;

import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.IntentoFallido;
import com.gardentwelve.model.estructuras.Cola;
import com.gardentwelve.model.estructuras.Pila;
import com.gardentwelve.view.EnvioView;

/**
 * Controlador que orquesta las operaciones sobre envíos (Cola)
 * e intentos de entrega fallidos (Pila).
 * Recibe acciones desde la View, opera sobre el Model, y devuelve
 * resultados a la View. No accede a System.out ni Scanner directamente.
 */
public class EnvioController {
    private final Cola cola;
    private final Pila pila;
    private final EnvioView vista;

    public EnvioController(Cola cola, Pila pila, EnvioView vista) {
        this.cola = cola;
        this.pila = pila;
        this.vista = vista;
    }

    /** Solicita datos al usuario, crea un envío y lo encola (FIFO) */
    public void encolarEnvio() {
        String destino = vista.pedirDestino();
        Cliente cliente = new Cliente("9999999999", "Test", "Test", "t@t.com", "0000");
        Envio envio = new Envio(cliente, destino, 1.5);
        cola.encolar(envio);
        vista.mostrarEnvioEncolado(envio.getCodigoGuia(), destino);
    }

    /** Desencola el envío más antiguo de la cola (FIFO) */
    public void desencolarEnvio() {
        Envio sacado = cola.desencolar();
        if (sacado != null) {
            vista.mostrarEnvioDesencolado(sacado.getCodigoGuia());
        } else {
            vista.mostrarColaVacia();
        }
    }

    /** Solicita motivo al usuario, crea un intento fallido y lo apila (LIFO) */
    public void apilarIntentoFallido() {
        String motivo = vista.pedirMotivoFallo();
        pila.apilar(new IntentoFallido("GT-000", motivo, "Prueba"));
        vista.mostrarIntentoApilado(motivo);
    }

    /** Desapila el intento fallido más reciente (LIFO) */
    public void desapilarIntentoFallido() {
        try {
            IntentoFallido fallido = pila.desapilar();
            vista.mostrarIntentoDesapilado(fallido.getMotivo());
        } catch (Exception e) {
            vista.mostrarPilaVacia();
        }
    }
}
