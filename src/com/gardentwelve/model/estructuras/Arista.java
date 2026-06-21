package com.gardentwelve.model.estructuras;

public class Arista {
    /** Attribute declaration */
    private final NodoParroquia destino;
    private final int pesoMinutos;

    /** Constructors & Destructors */
    public Arista(NodoParroquia destino, int pesoMinutos) {
        this.destino = destino;
        this.pesoMinutos = pesoMinutos;
    }

    /** Getters & Setters */
    public NodoParroquia getDestino() {
        return destino;
    }

    public int getPesoMinutos() {
        return pesoMinutos;
    }

    @Override
    public String toString() {
        return "Arista{" + destino.getNombre() + ", " + pesoMinutos + " min}";
    }
}