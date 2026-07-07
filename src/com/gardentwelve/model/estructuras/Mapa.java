package com.gardentwelve.model.estructuras;

import com.gardentwelve.model.Paquete;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Mapa {
    /** Attribute declaration */
    private HashMap<String, Paquete> mapaPaquetes;

    /** Constructors & Destructors */
    public Mapa() {
        this.mapaPaquetes = new HashMap<>();
    }

    /** Specific Methods of MapaRastreo class */

    /**
     * Registra un paquete en el mapa asociado a su codigo de guia
     * Complejidad: O(1) en promedio
     * @param codigoGuia Codigo unico del paquete (key)
     * @param paquete     El paquete a registrar (value)
     */
    public void registrar(String codigoGuia, Paquete paquete) {
        mapaPaquetes.put(codigoGuia, paquete);
    }

    /**
     * Busca un paquete por su codigo de guia
     * Complejidad: O(1) en promedio
     * @param codigoGuia Codigo unico del paquete
     * @return El paquete encontrado, o null si no existe
     */
    public Paquete buscar(String codigoGuia) {
        return mapaPaquetes.get(codigoGuia);
    }

    /**
     * Verifica si existe un paquete con el codigo de guia dado
     * Complejidad: O(1) en promedio
     * @param codigoGuia Codigo unico del paquete
     * @return true si existe, false en caso contrario
     */
    public boolean existe(String codigoGuia) {
        return mapaPaquetes.containsKey(codigoGuia);
    }

    /**
     * Elimina un paquete del mapa por su codigo de guia
     * Complejidad: O(1) en promedio
     * @param codigoGuia Codigo unico del paquete a eliminar
     */
    public void eliminar(String codigoGuia) {
        mapaPaquetes.remove(codigoGuia);
    }

    public List<Paquete> listarTodos() {
        return new ArrayList<>(mapaPaquetes.values());
    }

    public void limpiar() {
        mapaPaquetes.clear();
    }

    /** Getters & Setters */
    public int getTotalPaquetes() {
        return mapaPaquetes.size();
    }
}

