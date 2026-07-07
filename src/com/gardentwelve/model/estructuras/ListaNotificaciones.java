package com.gardentwelve.model.estructuras;

import com.gardentwelve.model.Notificacion;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ListaNotificaciones {
    private final List<Notificacion> notificaciones;
    private final List<Consumer<Notificacion>> listeners;

    public ListaNotificaciones() {
        this.notificaciones = new ArrayList<>();
        this.listeners = new ArrayList<>();
    }

    public void agregarNotificacion(Notificacion n) {
        notificaciones.add(n);
        notificarListeners(n);
    }

    public void limpiar() {
        notificaciones.clear();
    }

    public List<Notificacion> obtenerTodas() {
        return new ArrayList<>(notificaciones);
    }

    public void agregarListener(Consumer<Notificacion> listener) {
        listeners.add(listener);
    }

    public void removerListener(Consumer<Notificacion> listener) {
        listeners.remove(listener);
    }

    private void notificarListeners(Notificacion n) {
        for (Consumer<Notificacion> listener : listeners) {
            listener.accept(n);
        }
    }
}
