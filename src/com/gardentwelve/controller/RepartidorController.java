package com.gardentwelve.controller;

import com.gardentwelve.model.EstadoRepartidor;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.model.estructuras.ListaRepartidores;
import com.gardentwelve.view.RepartidorView;

import java.util.ArrayList;
import java.util.List;

/**
 * Controlador que orquesta las operaciones sobre repartidores (ListaRepartidores).
 * Cubre la US-4 (Verificación de Estado Legal del Repartidor).
 * Recibe acciones desde la View, opera sobre el Model, y devuelve
 * resultados a la View. No accede a System.out ni Scanner directamente.
 */
public class RepartidorController {
    private final ListaRepartidores listaRepartidores;
    private final RepartidorView vista;

    public RepartidorController(ListaRepartidores listaRepartidores, RepartidorView vista) {
        this.listaRepartidores = listaRepartidores;
        this.vista = vista;
    }

    /** Solicita todos los datos al usuario, valida, crea un repartidor y lo registra */
    public void registrarRepartidor() {
        String cedula = vista.pedirCedula();
        String nombre = vista.pedirNombre();
        String apellido = vista.pedirApellido();
        String licencia = vista.pedirLicencia();

        Repartidor repartidor = new Repartidor(cedula, nombre, apellido, licencia);

        try {
            repartidor.validar();
            listaRepartidores.registrarRepartidor(repartidor);
            vista.mostrarRepartidorRegistrado();
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    /**
     * Solicita cédula al usuario y busca el repartidor.
     * Muestra su estado legal (Activo, Suspendido, Inactivo) — US-4.
     */
    public void buscarRepartidor() {
        String cedula = vista.pedirCedula();
        Repartidor repartidor = listaRepartidores.buscarPorCedula(cedula);
        if (repartidor != null) {
            vista.mostrarRepartidor(
                    repartidor.getCedula(),
                    repartidor.getNombre(),
                    repartidor.getApellido(),
                    repartidor.getLicencia(),
                    repartidor.getEstado().getDescripcion()
            );
        } else {
            vista.mostrarRepartidorNoEncontrado();
        }
    }

    /** Obtiene todos los repartidores y los presenta a través de la vista */
    public void listarRepartidores() {
        List<String[]> datos = new ArrayList<>();
        for (Repartidor r : listaRepartidores.listarRepartidores()) {
            datos.add(new String[]{
                    r.getCedula(),
                    r.getNombre() + " " + r.getApellido(),
                    r.getEstado().getDescripcion()
            });
        }
        vista.mostrarListaRepartidores(datos);
    }

    /**
     * Cambia el estado de un repartidor (Activo/Suspendido/Inactivo).
     * Permite al gerente gestionar el estado legal — US-4.
     */
    public void cambiarEstadoRepartidor() {
        String cedula = vista.pedirCedula();
        Repartidor repartidor = listaRepartidores.buscarPorCedula(cedula);

        if (repartidor == null) {
            vista.mostrarRepartidorNoEncontrado();
            return;
        }

        String opcion = vista.pedirNuevoEstado();
        EstadoRepartidor nuevoEstado = switch (opcion) {
            case "1" -> EstadoRepartidor.ACTIVO;
            case "2" -> EstadoRepartidor.SUSPENDIDO;
            case "3" -> EstadoRepartidor.INACTIVO;
            default -> null;
        };

        if (nuevoEstado != null) {
            repartidor.setEstado(nuevoEstado);
            vista.mostrarEstadoActualizado(
                    repartidor.getNombre() + " " + repartidor.getApellido(),
                    nuevoEstado.getDescripcion()
            );
        } else {
            vista.mostrarError("Opción no válida.");
        }
    }
}
