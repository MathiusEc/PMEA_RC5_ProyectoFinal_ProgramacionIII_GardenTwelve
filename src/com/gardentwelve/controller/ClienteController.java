package com.gardentwelve.controller;

import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.estructuras.ListaClientes;
import com.gardentwelve.view.ClienteView;

import java.util.ArrayList;
import java.util.List;

/**
 * Controlador que orquesta las operaciones sobre clientes (ListaClientes).
 * Recibe acciones desde la View, opera sobre el Model, y devuelve
 * resultados a la View. No accede a System.out ni Scanner directamente.
 */
public class ClienteController {
    private final ListaClientes listaClientes;
    private final ClienteView vista;

    public ClienteController(ListaClientes listaClientes, ClienteView vista) {
        this.listaClientes = listaClientes;
        this.vista = vista;
    }

    /** Solicita todos los datos al usuario, valida, crea un cliente y lo registra */
    public void registrarCliente() {
        String cedula = vista.pedirCedula();
        String nombre = vista.pedirNombre();
        String apellido = vista.pedirApellido();
        String email = vista.pedirEmail();
        String telefono = vista.pedirTelefono();

        Cliente cliente = new Cliente(cedula, nombre, apellido, email, telefono);

        try {
            cliente.validar();
            listaClientes.registrarCliente(cliente);
            vista.mostrarClienteRegistrado();
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    /** Solicita cédula al usuario y busca el cliente correspondiente */
    public void buscarCliente() {
        String cedula = vista.pedirCedula();
        Cliente cliente = listaClientes.buscarPorCedula(cedula);
        if (cliente != null) {
            vista.mostrarCliente(
                    cliente.getCedula(),
                    cliente.getNombre(),
                    cliente.getApellido(),
                    cliente.getEmail(),
                    cliente.getTelefono()
            );
        } else {
            vista.mostrarClienteNoEncontrado();
        }
    }

    /** Obtiene todos los clientes y los presenta a través de la vista */
    public void listarClientes() {
        List<String[]> datos = new ArrayList<>();
        for (Cliente c : listaClientes.listarClientes()) {
            datos.add(new String[]{c.getCedula(), c.getNombre() + " " + c.getApellido()});
        }
        vista.mostrarListaClientes(datos);
    }
}

