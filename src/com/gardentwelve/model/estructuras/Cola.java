package com.gardentwelve.model.estructuras;

import com.gardentwelve.model.Envio;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Cola {
    /** Attribute declaration */
    private Queue<Envio> cola;

    /** Constructors & Destructors */
    public Cola() {
        this.cola = new LinkedList<>();
    }

    /** Specific Methods of ColaDespacho class */

    /**
     * Encola un envio al final de la cola (FIFO)
     * Complejidad: O(1) - operacion constante
     * @param envio El envio a encolar
     */
    public void encolar(Envio envio) {
        cola.offer(envio);
    }

    /**
     * Desencola el primer envio de la cola (FIFO)
     * Complejidad: O(1) - operacion constante
     * @return El envio mas antiguo, o null si la cola esta vacia
     */
    public Envio desencolar() {
        return cola.poll();
    }

    /**
     * Obtiene el primer envio sin eliminarlo de la cola
     * Complejidad: O(1) - operacion constante
     * @return El primer envio, o null si la cola esta vacia
     */
    public Envio verPrimero() {
        return cola.peek();
    }

    /**
     * Obtiene todos los envios sin modificar la cola
     * @return Lista con todos los envios en orden FIFO
     */
    public List<Envio> listarTodos() {
        return new ArrayList<>(cola);
    }

    public void limpiar() {
        cola.clear();
    }

    /** Getters & Setters */
    public int getTamaño() {
        return cola.size();
    }

    public boolean estaVacia() {
        return cola.isEmpty();
    }
}

