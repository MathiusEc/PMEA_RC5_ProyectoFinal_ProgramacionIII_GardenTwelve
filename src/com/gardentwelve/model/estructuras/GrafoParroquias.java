package com.gardentwelve.model.estructuras;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GrafoParroquias {
    /** Attribute declaration */
    private final Map<String, NodoParroquia> nodos;

    /** Constructors & Destructors */
    public GrafoParroquias() {
        this.nodos = new HashMap<>();
        inicializarGrafoDMQ();
    }

    /** Specific Methods of GrafoParroquias class */

    /**
     * Agrega un nodo (parroquia) al grafo
     * Complejidad: O(1)
     * @param nombre Nombre de la parroquia
     * @param x Coordenada X (0-1 normalizada)
     * @param y Coordenada Y (0-1 normalizada)
     */
    public void agregarNodo(String nombre, double x, double y) {
        nodos.put(nombre, new NodoParroquia(nombre, x, y));
    }

    /**
     * Agrega una arista bidireccional entre dos parroquias
     * Complejidad: O(1)
     * @param origen Nombre parroquia origen
     * @param destino Nombre parroquia destino
     * @param pesoMinutos Peso en minutos
     */
    public void agregarArista(String origen, String destino, int pesoMinutos) {
        NodoParroquia nOrigen = nodos.get(origen);
        NodoParroquia nDestino = nodos.get(destino);
        if (nOrigen != null && nDestino != null) {
            nOrigen.agregarArista(nDestino, pesoMinutos);
            nDestino.agregarArista(nOrigen, pesoMinutos);
        }
    }

    /**
     * Obtiene un nodo por su nombre
     * Complejidad: O(1)
     * @param nombre Nombre de la parroquia
     * @return NodoParroquia o null si no existe
     */
    public NodoParroquia getNodo(String nombre) {
        return nodos.get(nombre);
    }

    /**
     * Obtiene todos los nodos del grafo
     * Complejidad: O(V)
     * @return Lista de todas las parroquias
     */
    public List<NodoParroquia> getTodosNodos() {
        return new ArrayList<>(nodos.values());
    }

    /**
     * Inicializa el grafo con las parroquias del DMQ y sus conexiones
     * Datos basados en Distrito Metropolitano de Quito
     * Coordenadas normalizadas (0.0 - 1.0) para renderizado escalable
     * Complejidad: O(V + E)
     */
    public void inicializarGrafoDMQ() {
        // ===== ZONA NORTE (Calderón, El Condado, Carcelén) =====
        agregarNodo("Iñaquito", 0.50, 0.15);
        agregarNodo("Jipijapa", 0.38, 0.12);
        agregarNodo("Kennedy", 0.28, 0.12);
        agregarNodo("San Isidro del Inca", 0.20, 0.10);
        agregarNodo("El Condado", 0.15, 0.15);
        agregarNodo("Calderón", 0.20, 0.04);
        agregarNodo("Carcelén", 0.22, 0.18);
        agregarNodo("Ponceano", 0.28, 0.20);
        agregarNodo("Cotocollao", 0.35, 0.22);
        agregarNodo("Rumipamba", 0.55, 0.22);
        agregarNodo("Cochapamba", 0.60, 0.28);
        agregarNodo("La Concepción", 0.42, 0.22);
        agregarNodo("Comité del Pueblo", 0.22, 0.25);

        // ===== ZONA NORDESTE (Cumbayá y Valles) =====
        agregarNodo("Cumbayá", 0.75, 0.08);

        // ===== ZONA CENTRO (Centro Histórico y alrededores) =====
        agregarNodo("Belisario Quevedo", 0.52, 0.30);
        agregarNodo("La Mariscal", 0.48, 0.35);
        agregarNodo("San Juan", 0.45, 0.42);
        agregarNodo("Itchimbía", 0.40, 0.38);
        agregarNodo("Centro Histórico", 0.42, 0.48);
        agregarNodo("La Libertad", 0.45, 0.52);

        // ===== ZONA SUR (Chimbacalle, Solanda, Quitumbe) =====
        agregarNodo("Chimbacalle", 0.42, 0.56);
        agregarNodo("Puengasí", 0.35, 0.45);
        agregarNodo("La Magdalena", 0.42, 0.60);
        agregarNodo("Conocoto", 0.58, 0.62);
        agregarNodo("San Bartolo", 0.40, 0.64);
        agregarNodo("La Ferroviaria", 0.35, 0.66);
        agregarNodo("Solanda", 0.38, 0.68);
        agregarNodo("La Argelia", 0.33, 0.70);
        agregarNodo("Chillogallo", 0.43, 0.70);
        agregarNodo("Quitumbe", 0.45, 0.75);
        agregarNodo("La Ecuatoriana", 0.48, 0.73);
        agregarNodo("Guamaní", 0.50, 0.76);

        // ===== CONEXIONES (Aristas bidireccionales con pesos en minutos) =====
        // Iñaquito conecta con: Jipijapa (5), Rumipamba (4), Belisario Quevedo (6), La Mariscal (5)
        agregarArista("Iñaquito", "Jipijapa", 5);
        agregarArista("Iñaquito", "Rumipamba", 4);
        agregarArista("Iñaquito", "Belisario Quevedo", 6);
        agregarArista("Iñaquito", "La Mariscal", 5);

        // Jipijapa conecta con: Iñaquito (5), Kennedy (4), San Isidro del Inca (6)
        agregarArista("Jipijapa", "Kennedy", 4);
        agregarArista("Jipijapa", "San Isidro del Inca", 6);

        // Rumipamba conecta con: Iñaquito (4), Cochapamba (5), Belisario Quevedo (3)
        agregarArista("Rumipamba", "Cochapamba", 5);
        agregarArista("Rumipamba", "Belisario Quevedo", 3);

        // Belisario Quevedo conecta con: Iñaquito (6), Rumipamba (3), La Mariscal (4), San Juan (7)
        agregarArista("Belisario Quevedo", "La Mariscal", 4);
        agregarArista("Belisario Quevedo", "San Juan", 7);

        // La Mariscal (Mariscal Sucre) conecta con: Iñaquito (5), Belisario Quevedo (4), San Juan (5), Itchimbía (4)
        agregarArista("La Mariscal", "San Juan", 5);
        agregarArista("La Mariscal", "Itchimbía", 4);

        // San Juan conecta con: La Mariscal (5), Belisario Quevedo (7), Centro Histórico (3), La Libertad (4)
        agregarArista("San Juan", "Centro Histórico", 3);
        agregarArista("San Juan", "La Libertad", 4);

        // Itchimbía conecta con: La Mariscal (4), Centro Histórico (3), Puengasí (8)
        agregarArista("Itchimbía", "Centro Histórico", 3);
        agregarArista("Itchimbía", "Puengasí", 8);

        // Centro Histórico conecta con: San Juan (3), Itchimbía (3), La Libertad (3), Chimbacalle (6)
        agregarArista("Centro Histórico", "La Libertad", 3);
        agregarArista("Centro Histórico", "Chimbacalle", 6);

        // Chimbacalle conecta con: Centro Histórico (6), La Magdalena (4), San Bartolo (5), Puengasí (5)
        agregarArista("Chimbacalle", "La Magdalena", 4);
        agregarArista("Chimbacalle", "San Bartolo", 5);
        agregarArista("Chimbacalle", "Puengasí", 5);

        // La Magdalena conecta con: Chimbacalle (4), San Bartolo (4), La Ferroviaria (5), Conocoto (12)
        agregarArista("La Magdalena", "San Bartolo", 4);
        agregarArista("La Magdalena", "La Ferroviaria", 5);
        agregarArista("La Magdalena", "Conocoto", 12);

        // San Bartolo conecta con: Chimbacalle (5), La Magdalena (4), Solanda (4), La Ferroviaria (6)
        agregarArista("San Bartolo", "Solanda", 4);
        agregarArista("San Bartolo", "La Ferroviaria", 6);

        // Solanda conecta con: San Bartolo (4), La Argelia (5), Quitumbe (8), Chillogallo (7)
        agregarArista("Solanda", "La Argelia", 5);
        agregarArista("Solanda", "Quitumbe", 8);
        agregarArista("Solanda", "Chillogallo", 7);

        // Quitumbe conecta con: Solanda (8), Chillogallo (6), La Ecuatoriana (5), Guamaní (7)
        agregarArista("Quitumbe", "Chillogallo", 6);
        agregarArista("Quitumbe", "La Ecuatoriana", 5);
        agregarArista("Quitumbe", "Guamaní", 7);

        // Conocoto conecta con: La Magdalena (12), La Ecuatoriana (10)
        agregarArista("Conocoto", "La Ecuatoriana", 10);

        // ZONA NORTE - El Condado y Calderón
        agregarArista("Carcelén", "Ponceano", 4);
        agregarArista("El Condado", "Carcelén", 5);
        agregarArista("El Condado", "Calderón", 8);
        agregarArista("Calderón", "San Isidro del Inca", 12);

        // Ponceano conecta con: Carcelén (4), Cotocollao (4), Comité del Pueblo (6)
        agregarArista("Ponceano", "Cotocollao", 4);
        agregarArista("Ponceano", "Comité del Pueblo", 6);

        // Cotocollao conecta con: Ponceano (4), La Concepción (3), Cochapamba (5)
        agregarArista("Cotocollao", "La Concepción", 3);
        agregarArista("Cotocollao", "Cochapamba", 5);

        // La Concepción conecta con: Cotocollao (3), Kennedy (4), Rumipamba (5)
        agregarArista("La Concepción", "Kennedy", 4);
        agregarArista("La Concepción", "Rumipamba", 5);

        // Kennedy conecta con: La Concepción (4), Jipijapa (4), San Isidro del Inca (5)
        agregarArista("Kennedy", "San Isidro del Inca", 5);

        // ZONA NORDESTE - Cumbayá
        agregarArista("Cumbayá", "Iñaquito", 25);
        agregarArista("Cumbayá", "Rumipamba", 20);
    }

    /** Getters & Setters */
    public int getTotalNodos() {
        return nodos.size();
    }

    public int getTotalAristas() {
        int count = 0;
        for (NodoParroquia n : nodos.values()) {
            count += n.getAdyacentes().size();
        }
        return count / 2; // Bidireccional
    }
}