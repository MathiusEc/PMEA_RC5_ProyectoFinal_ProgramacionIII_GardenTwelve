package com.gardentwelve.model.estructuras;

import com.gardentwelve.model.Repartidor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Estructura de datos que gestiona repartidores mediante:
 * - HashMap: búsqueda O(1) por cédula
 * - ArrayList: listado ordenado por inserción
 * Mismo patrón arquitectónico que ListaClientes.
 */
public class ListaRepartidores {
    /** Attribute declaration */
    private HashMap<String, Repartidor> repartidoresPorCedula;
    private ArrayList<Repartidor> listaRepartidores;

    /** Constructors & Destructors */
    public ListaRepartidores() {
        this.repartidoresPorCedula = new HashMap<>();
        this.listaRepartidores = new ArrayList<>();
    }

    /** Specific Methods of ListaRepartidores class */

    /**
     * Registra un nuevo repartidor en ambas estructuras
     * HashMap: permite búsqueda O(1) por cédula
     * ArrayList: permite listado ordenado
     * @param repartidor El repartidor a registrar
     */
    public void registrarRepartidor(Repartidor repartidor) {
        boolean esNuevo = !repartidoresPorCedula.containsKey(repartidor.getCedula());
        repartidoresPorCedula.put(repartidor.getCedula(), repartidor);
        if (esNuevo) {
            listaRepartidores.add(repartidor);
        } else {
            int idx = listaRepartidores.indexOf(repartidoresPorCedula.get(repartidor.getCedula()));
            if (idx >= 0) listaRepartidores.set(idx, repartidor);
        }
    }

    /**
     * Busca un repartidor por su número de cédula
     * Complejidad: O(1) en promedio (HashMap)
     * @param cedula Número de cédula del repartidor
     * @return El repartidor encontrado, o null si no existe
     */
    public Repartidor buscarPorCedula(String cedula) {
        return repartidoresPorCedula.get(cedula);
    }

    /**
     * Obtiene la lista completa de repartidores registrados
     * Complejidad: O(1) - solo devuelve la referencia
     * @return Lista de todos los repartidores
     */
    public List<Repartidor> listarRepartidores() {
        return listaRepartidores;
    }

    /**
     * Elimina un repartidor por su cédula de ambas estructuras
     * Complejidad: O(n) por la búsqueda en ArrayList
     * @param cedula Número de cédula del repartidor a eliminar
     * @return true si se eliminó, false si no se encontró
     */
    public boolean eliminarRepartidor(String cedula) {
        Repartidor repartidor = repartidoresPorCedula.remove(cedula);
        if (repartidor != null) {
            listaRepartidores.remove(repartidor);
            return true;
        }
        return false;
    }

    public void limpiar() {
        repartidoresPorCedula.clear();
        listaRepartidores.clear();
    }

    /** Getters & Setters */
    public int getTotalRepartidores() {
        return listaRepartidores.size();
    }
}
