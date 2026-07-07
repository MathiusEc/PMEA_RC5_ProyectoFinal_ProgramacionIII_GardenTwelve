package com.gardentwelve.model.estructuras;

import com.gardentwelve.model.IntentoFallido;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Pila {
    /** Attribute declaration */
    private Stack<IntentoFallido> pila;

    /** Constructors & Destructors */
    public Pila() {
        this.pila = new Stack<>();
    }

    /** Specific Methods of PilaFallos class */

    /**
     * Apila un intento fallido en el tope de la pila (LIFO)
     * Complejidad: O(1) - operacion constante
     * @param intento El intento fallido a registrar
     */
    public void apilar(IntentoFallido intento) {
        pila.push(intento);
    }

    /**
     * Desapila el intento fallido del tope (LIFO)
     * Complejidad: O(1) - operacion constante
     * @return El intento mas reciente, o lanza EmptyStackException si esta vacia
     */
    public IntentoFallido desapilar() {
        return pila.pop();
    }

    /**
     * Obtiene el intento fallido del tope sin eliminarlo
     * Complejidad: O(1) - operacion constante
     * @return El intento mas reciente, o lanza EmptyStackException si esta vacia
     */
    public IntentoFallido verTope() {
        return pila.peek();
    }

    /**
     * Obtiene todos los intentos fallidos almacenados (sin modificarlos)
     * @return Lista con todos los intentos en orden LIFO
     */
    public List<IntentoFallido> obtenerTodos() {
        return new ArrayList<>(pila);
    }

    public void limpiar() {
        pila.clear();
    }

    /** Getters & Setters */
    public int getTamaño() {
        return pila.size();
    }

    public boolean estaVacia() {
        return pila.isEmpty();
    }
}

