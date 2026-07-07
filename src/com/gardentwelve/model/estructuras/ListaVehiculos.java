package com.gardentwelve.model.estructuras;

import com.gardentwelve.model.Vehiculo;
import java.util.ArrayList;
import java.util.List;

public class ListaVehiculos {
    private final List<Vehiculo> vehiculos;

    public ListaVehiculos() {
        this.vehiculos = new ArrayList<>();
    }

    public void registrarVehiculo(Vehiculo v) {
        if (buscarPorPlaca(v.getPlaca()) == null) {
            vehiculos.add(v);
        }
    }

    public Vehiculo buscarPorPlaca(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    public void limpiar() {
        vehiculos.clear();
    }

    public List<Vehiculo> listarVehiculos() {
        return new ArrayList<>(vehiculos);
    }
}
