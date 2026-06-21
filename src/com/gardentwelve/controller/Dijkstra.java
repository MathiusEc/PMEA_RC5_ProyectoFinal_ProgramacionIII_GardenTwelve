package com.gardentwelve.controller;

import com.gardentwelve.model.estructuras.Arista;
import com.gardentwelve.model.estructuras.GrafoParroquias;
import com.gardentwelve.model.estructuras.NodoParroquia;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Dijkstra {

    public static class ResultadoDijkstra {
        private final List<NodoParroquia> camino;
        private final int distanciaTotalMinutos;
        private final boolean encontrado;

        public ResultadoDijkstra(List<NodoParroquia> camino, int distanciaTotalMinutos, boolean encontrado) {
            this.camino = camino;
            this.distanciaTotalMinutos = distanciaTotalMinutos;
            this.encontrado = encontrado;
        }

        public List<NodoParroquia> getCamino() {
            return camino;
        }

        public int getDistanciaTotalMinutos() {
            return distanciaTotalMinutos;
        }

        public boolean isEncontrado() {
            return encontrado;
        }

        @Override
        public String toString() {
            if (!encontrado) {
                return "ResultadoDijkstra{NO ENCONTRADO}";
            }
            StringBuilder sb = new StringBuilder("ResultadoDijkstra{");
            sb.append("camino=[");
            for (int i = 0; i < camino.size(); i++) {
                sb.append(camino.get(i).getNombre());
                if (i < camino.size() - 1) sb.append(" -> ");
            }
            sb.append("], distancia=").append(distanciaTotalMinutos).append(" min}");
            return sb.toString();
        }
    }

    /**
     * Calcula la ruta mas corta desde origen hasta destino usando Dijkstra
     * Origen fijo: "Iñaquito" (almacén central)
     * Complejidad: O((V + E) log V) con PriorityQueue (min-heap)
     * 
     * @param grafo Grafo de parroquias del DMQ
     * @param origen Nombre parroquia origen (siempre "Iñaquito")
     * @param destino Nombre parroquia destino
     * @return ResultadoDijkstra con camino y distancia total
     */
    public static ResultadoDijkstra calcularRutaMasCorta(GrafoParroquias grafo, String origen, String destino) {
        NodoParroquia nodoOrigen = grafo.getNodo(origen);
        NodoParroquia nodoDestino = grafo.getNodo(destino);

        if (nodoOrigen == null || nodoDestino == null) {
            return new ResultadoDijkstra(new ArrayList<>(), -1, false);
        }

        // Mapas para distancias y predecesores
        Map<NodoParroquia, Integer> distancias = new HashMap<>();
        Map<NodoParroquia, NodoParroquia> predecesores = new HashMap<>();

        // Inicializar distancias a infinito
        for (NodoParroquia nodo : grafo.getTodosNodos()) {
            distancias.put(nodo, Integer.MAX_VALUE);
        }
        distancias.put(nodoOrigen, 0);

        // PriorityQueue (min-heap) ordenado por distancia
        PriorityQueue<NodoParroquia> cola = new PriorityQueue<>(
                (a, b) -> distancias.get(a) - distancias.get(b)
        );
        cola.add(nodoOrigen);

        // Conjunto de nodos visitados
        Map<NodoParroquia, Boolean> visitados = new HashMap<>();

        while (!cola.isEmpty()) {
            NodoParroquia actual = cola.poll();

            if (visitados.getOrDefault(actual, false)) {
                continue;
            }
            visitados.put(actual, true);

            // Si llegamos al destino, terminamos
            if (actual.equals(nodoDestino)) {
                break;
            }

            // Relajar aristas adyacentes
            for (Arista arista : actual.getAdyacentes()) {
                NodoParroquia vecino = arista.getDestino();
                if (visitados.getOrDefault(vecino, false)) {
                    continue;
                }

                int nuevaDistancia = distancias.get(actual) + arista.getPesoMinutos();
                if (nuevaDistancia < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDistancia);
                    predecesores.put(vecino, actual);
                    cola.add(vecino);
                }
            }
        }

        // Reconstruir camino
        if (distancias.get(nodoDestino) == Integer.MAX_VALUE) {
            return new ResultadoDijkstra(new ArrayList<>(), -1, false);
        }

        List<NodoParroquia> camino = new ArrayList<>();
        NodoParroquia actual = nodoDestino;
        while (actual != null) {
            camino.add(0, actual);
            actual = predecesores.get(actual);
        }

        return new ResultadoDijkstra(camino, distancias.get(nodoDestino), true);
    }

    /**
     * Calcula ruta desde Iñaquito (origen fijo) hasta destino
     * @param grafo Grafo de parroquias
     * @param destino Parroquia destino
     * @return ResultadoDijkstra
     */
    public static ResultadoDijkstra calcularDesdeInaquito(GrafoParroquias grafo, String destino) {
        return calcularRutaMasCorta(grafo, "Iñaquito", destino);
    }
}