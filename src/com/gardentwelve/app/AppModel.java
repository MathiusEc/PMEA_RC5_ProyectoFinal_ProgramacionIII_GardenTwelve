package com.gardentwelve.app;

import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.EstadoRepartidor;
import com.gardentwelve.model.IntentoFallido;
import com.gardentwelve.model.Paquete;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.model.Rol;
import com.gardentwelve.model.Usuario;
import com.gardentwelve.model.estructuras.Cola;
import com.gardentwelve.model.estructuras.GrafoParroquias;
import com.gardentwelve.model.estructuras.ListaClientes;
import com.gardentwelve.model.estructuras.ListaNotificaciones;
import com.gardentwelve.model.Notificacion;
import com.gardentwelve.model.estructuras.ListaRepartidores;
import com.gardentwelve.model.estructuras.ListaUsuarios;
import com.gardentwelve.model.estructuras.ListaVehiculos;
import com.gardentwelve.model.estructuras.Mapa;
import com.gardentwelve.model.estructuras.Pila;
import com.gardentwelve.model.persistencia.CSVManager;

public class AppModel {

    private final Cola cola;
    private final Pila pila;
    private final Mapa mapa;
    private final GrafoParroquias grafoParroquias;
    private final ListaClientes listaClientes;
    private final ListaRepartidores listaRepartidores;
    private final ListaUsuarios listaUsuarios;
    private final ListaNotificaciones listaNotificaciones;
    private final ListaVehiculos listaVehiculos;

    public AppModel() {
        this.cola = new Cola();
        this.pila = new Pila();
        this.mapa = new Mapa();
        this.grafoParroquias = new GrafoParroquias();
        this.listaClientes = new ListaClientes();
        this.listaRepartidores = new ListaRepartidores();
        this.listaUsuarios = new ListaUsuarios();
        this.listaNotificaciones = new ListaNotificaciones();
        this.listaVehiculos = new ListaVehiculos();
        
        Envio.setOnEstadoCambiadoListener(envio -> {
            if (envio.getEstado() == EstadoEnvio.EN_DESTINO) {
                String cedula = envio.getCliente() != null ? envio.getCliente().getCedula() : "";
                String repName = envio.getRepartidor() != null ? envio.getRepartidor().getNombre() + " " + envio.getRepartidor().getApellido() : "un repartidor";
                Notificacion n = new Notificacion(
                    envio.getCodigoGuia(),
                    cedula,
                    "Su paquete ha llegado al destino (" + envio.getDestinoCompleto() + ") entregado por " + repName + ".",
                    java.time.LocalDateTime.now()
                );
                listaNotificaciones.agregarNotificacion(n);
                guardarCSV(); // persistir inmediatamente
            }
        });
    }

    public void cargarDemo() {
        // Clientes (solo cedulas 17 = Pichincha/Quito)
        Cliente c1 = new Cliente("1712345678", "Juan", "Perez", "juan@test.com", "0999999999");
        Cliente c2 = new Cliente("1798765432", "Maria", "Gomez", "maria@test.com", "0988888888");
        listaClientes.registrarCliente(c1);
        listaClientes.registrarCliente(c2);

        // Repartidores
        Repartidor r1 = new Repartidor("1722222222", "Luis", "Mendez", "LIC-001");
        r1.setEstado(EstadoRepartidor.ACTIVO);
        Repartidor r2 = new Repartidor("1733333333", "Ana", "Torres", "LIC-002");
        r2.setEstado(EstadoRepartidor.INACTIVO);
        listaRepartidores.registrarRepartidor(r1);
        listaRepartidores.registrarRepartidor(r2);

        // Paquetes
        Paquete p1 = new Paquete("GT-1000", "Electrónicos - Laptop", 2.5, "Fragil");
        Paquete p2 = new Paquete("GT-1001", "Ropa y Accesorios", 1.0, "Normal");
        mapa.registrar(p1.getCodigoGuia(), p1);
        mapa.registrar(p2.getCodigoGuia(), p2);

        // Envíos con estados variados y asignaciones completas (DMQ)
        Envio e1 = new Envio(c1, "Jipijapa - Mall El Jardin", "Jipijapa", "Mall El Jardin", 2.5);
        e1.setPaquete(p1);
        e1.setRepartidor(r1);
        e1.setEstado(EstadoEnvio.EN_RUTA);
        cola.encolar(e1);

        Envio e2 = new Envio(c2, "San Juan - Mercado Central", "San Juan", "Mercado Central", 1.0);
        e2.setPaquete(p2);
        e2.setRepartidor(r1);
        e2.setEstado(EstadoEnvio.EN_DESPACHO);
        cola.encolar(e2);

        // Intentos fallidos sincronizados con códigos reales
        pila.apilar(new IntentoFallido("GT-1000", "Nadie en casa", "Timbre averiado, no contestaron llamadas."));
        pila.apilar(new IntentoFallido("GT-1001", "Direccion incorrecta", "La calle especificada no existe en la zona."));

        // Usuarios
        listaUsuarios.registrarUsuario(new Usuario("admin", "admin", Rol.ADMIN, ""));
        listaUsuarios.registrarUsuario(new Usuario("cliente1", "1234", Rol.CLIENTE, "1712345678"));
        listaUsuarios.registrarUsuario(new Usuario("repartidor1", "5678", Rol.REPARTIDOR, "1722222222"));
    }

    public void cargarCSV() {
        CSVManager.cargar(this);
    }

    public void guardarCSV() {
        CSVManager.guardar(this);
    }

    public Cola getCola() {
        return cola;
    }

    public Pila getPila() {
        return pila;
    }

    public Mapa getMapa() {
        return mapa;
    }

    public ListaClientes getListaClientes() {
        return listaClientes;
    }

    public ListaRepartidores getListaRepartidores() {
        return listaRepartidores;
    }

    public ListaUsuarios getListaUsuarios() {
        return listaUsuarios;
    }

    public GrafoParroquias getGrafoParroquias() {
        return grafoParroquias;
    }

    public ListaNotificaciones getListaNotificaciones() {
        return listaNotificaciones;
    }

    public ListaVehiculos getListaVehiculos() {
        return listaVehiculos;
    }
}
