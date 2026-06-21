package com.gardentwelve.controller;

import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.IntentoFallido;
import com.gardentwelve.model.estructuras.Cola;
import com.gardentwelve.model.estructuras.ListaClientes;
import com.gardentwelve.model.estructuras.Pila;
import com.gardentwelve.model.util.DateUtils;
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
    private final ListaClientes listaClientes;
    private final EnvioView vista;

    public EnvioController(Cola cola, Pila pila, ListaClientes listaClientes, EnvioView vista) {
        this.cola = cola;
        this.pila = pila;
        this.listaClientes = listaClientes;
        this.vista = vista;
    }

    /**
     * Solicita datos al usuario, busca al cliente real por cédula,
     * crea un envío válido y lo encola (FIFO).
     */
    public void encolarEnvio() {
        String cedula = vista.pedirCedulaCliente();
        Cliente cliente = listaClientes.buscarPorCedula(cedula);

        if (cliente == null) {
            vista.mostrarClienteNoEncontrado();
            return;
        }

        String parroquia = vista.pedirParroquia();
        String referencia = vista.pedirReferencia();
        double peso;
        try {
            peso = vista.pedirPeso();
        } catch (Exception e) {
            vista.mostrarError("El peso ingresado no es válido.");
            return;
        }

        String destinoCompleto = parroquia;
        if (referencia != null && !referencia.isEmpty()) {
            destinoCompleto += " - " + referencia;
        }

        Envio envio = new Envio(cliente, destinoCompleto, parroquia, referencia, peso);

        try {
            envio.validar();
            cola.encolar(envio);
            vista.mostrarEnvioEncolado(
                    envio.getCodigoGuia(),
                    destinoCompleto,
                    cliente.getNombre() + " " + cliente.getApellido()
            );
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    /**
     * Desencola el envío más antiguo de la cola (FIFO)
     * y actualiza su estado a EN_DESPACHO.
     */
    public void desencolarEnvio() {
        Envio sacado = cola.desencolar();
        if (sacado != null) {
            sacado.setEstado(EstadoEnvio.EN_DESPACHO);
            vista.mostrarEnvioDesencolado(
                    sacado.getCodigoGuia(),
                    sacado.getDestino(),
                    sacado.getEstado().getDescripcion()
            );
        } else {
            vista.mostrarColaVacia();
        }
    }

    /**
     * Solicita código de guía y motivo al usuario, crea un intento
     * fallido completo y lo apila (LIFO).
     */
    public void apilarIntentoFallido() {
        String codigoGuia = vista.pedirCodigoGuia();
        String motivo = vista.pedirMotivoFallo();
        String notas = vista.pedirNotasFallo();

        IntentoFallido intento = new IntentoFallido(codigoGuia, motivo, notas);
        pila.apilar(intento);
        vista.mostrarIntentoApilado(codigoGuia, motivo);
    }

    /** Desapila el intento fallido más reciente (LIFO) */
    public void desapilarIntentoFallido() {
        try {
            IntentoFallido fallido = pila.desapilar();
            vista.mostrarIntentoDesapilado(
                    fallido.getCodigoGuia(),
                    fallido.getMotivo(),
                    DateUtils.format(fallido.getFecha())
            );
        } catch (Exception e) {
            vista.mostrarPilaVacia();
        }
    }
}
