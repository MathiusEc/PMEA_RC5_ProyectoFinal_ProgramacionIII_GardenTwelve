package com.gardentwelve.model.estructuras;

import com.gardentwelve.model.Cliente;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ListaClientes {
    /** Attribute declaration */
    private HashMap<String, Cliente> clientesPorCedula;
    private ArrayList<Cliente> listaClientes;

    /** Constructors & Destructors */
    public ListaClientes() {
        this.clientesPorCedula = new HashMap<>();
        this.listaClientes = new ArrayList<>();
    }

    /** Specific Methods of GestorClientes class */

    /**
     * Registra un nuevo cliente en ambas estructuras
     * HashMap: permite busqueda O(1) por cedula
     * ArrayList: permite listado ordenado
     * No duplica si la cedula ya existe
     * @param cliente El cliente a registrar
     */
    public void registrarCliente(Cliente cliente) {
        boolean esNuevo = !clientesPorCedula.containsKey(cliente.getCedula());
        clientesPorCedula.put(cliente.getCedula(), cliente);
        if (esNuevo) {
            listaClientes.add(cliente);
        } else {
            int idx = listaClientes.indexOf(clientesPorCedula.get(cliente.getCedula()));
            if (idx >= 0) listaClientes.set(idx, cliente);
        }
    }

    /**
     * Busca un cliente por su numero de cedula
     * Complejidad: O(1) en promedio (HashMap)
     * @param cedula Numero de cedula del cliente
     * @return El cliente encontrado, o null si no existe
     */
    public Cliente buscarPorCedula(String cedula) {
        return clientesPorCedula.get(cedula);
    }

    /**
     * Obtiene la lista completa de clientes registrados
     * Complejidad: O(1) - solo devuelve la referencia
     * @return Lista de todos los clientes
     */
    public List<Cliente> listarClientes() {
        return listaClientes;
    }

    /**
     * Elimina un cliente por su cedula de ambas estructuras
     * Complejidad: O(n) por la busqueda en ArrayList
     * @param cedula Numero de cedula del cliente a eliminar
     * @return true si se elimino, false si no se encontro
     */
    public boolean eliminarCliente(String cedula) {
        Cliente cliente = clientesPorCedula.remove(cedula);
        if (cliente != null) {
            listaClientes.remove(cliente);
            return true;
        }
        return false;
    }

    public void limpiar() {
        clientesPorCedula.clear();
        listaClientes.clear();
    }

    /** Getters & Setters */
    public int getTotalClientes() {
        return listaClientes.size();
    }
}

