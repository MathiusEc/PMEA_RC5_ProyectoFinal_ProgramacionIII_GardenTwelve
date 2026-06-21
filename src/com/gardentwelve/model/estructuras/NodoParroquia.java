package com.gardentwelve.model.estructuras;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NodoParroquia {
    /** Attribute declaration */
    private final String nombre;
    private final double x;
    private final double y;
    private final List<Arista> adyacentes;

    /** Constructors & Destructors */
    public NodoParroquia(String nombre, double x, double y) {
        this.nombre = nombre;
        this.x = x;
        this.y = y;
        this.adyacentes = new ArrayList<>();
    }

    /** Specific Methods of NodoParroquia class */

    /**
     * Agrega una arista de conexion a otra parroquia
     * Complejidad: O(1)
     * @param destino Nodo destino
     * @param pesoMinutos Peso en minutos
     */
    public void agregarArista(NodoParroquia destino, int pesoMinutos) {
        this.adyacentes.add(new Arista(destino, pesoMinutos));
    }

    /**
     * Obtiene las aristas adyacentes
     * Complejidad: O(1)
     * @return Lista de aristas
     */
    public List<Arista> getAdyacentes() {
        return new ArrayList<>(adyacentes);
    }

    /** Getters & Setters */
    public String getNombre() {
        return nombre;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public String toString() {
        return "NodoParroquia{" + nombre + " (" + x + "," + y + ")}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NodoParroquia that)) return false;
        return Objects.equals(nombre, that.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}