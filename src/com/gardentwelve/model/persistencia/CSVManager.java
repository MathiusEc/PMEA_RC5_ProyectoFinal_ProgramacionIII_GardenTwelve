package com.gardentwelve.model.persistencia;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.*;
import com.gardentwelve.model.util.DateUtils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class CSVManager {

    private static final String DIR_DATOS = "data";
    private static final String ARCHIVO_CLIENTES = DIR_DATOS + "/clientes.csv";
    private static final String ARCHIVO_REPARTIDORES = DIR_DATOS + "/repartidores.csv";
    private static final String ARCHIVO_ENVIOS = DIR_DATOS + "/envios.csv";
    private static final String ARCHIVO_PAQUETES = DIR_DATOS + "/paquetes.csv";
    private static final String ARCHIVO_INTENTOS = DIR_DATOS + "/intentos_fallidos.csv";
    private static final String ARCHIVO_USUARIOS = DIR_DATOS + "/usuarios.csv";
    private static final String ARCHIVO_NOTIFICACIONES = DIR_DATOS + "/notificaciones.csv";
    private static final String ARCHIVO_VEHICULOS = DIR_DATOS + "/vehiculos.csv";
    private static final String SEPARADOR = ";";

    public static void cargar(AppModel model) {
        try {
            Files.createDirectories(Path.of(DIR_DATOS));
        } catch (IOException e) {
            System.err.println("No se pudo crear directorio data/: " + e.getMessage());
            return;
        }

        cargarVehiculos(model);
        cargarClientes(model);
        cargarRepartidores(model);
        cargarEnvios(model);
        cargarPaquetes(model);
        cargarIntentosFallidos(model);
        cargarUsuarios(model);
        cargarNotificaciones(model);
    }

    public static void guardar(AppModel model) {
        try {
            Files.createDirectories(Path.of(DIR_DATOS));
        } catch (IOException e) {
            System.err.println("No se pudo crear directorio data/: " + e.getMessage());
            return;
        }

        guardarVehiculos(model);
        guardarClientes(model);
        guardarRepartidores(model);
        guardarEnvios(model);
        guardarPaquetes(model);
        guardarIntentosFallidos(model);
        guardarUsuarios(model);
        guardarNotificaciones(model);
    }

    // ==================== CARGA ====================

    private static void cargarClientes(AppModel model) {
        File archivo = new File(ARCHIVO_CLIENTES);
        if (!archivo.exists()) return;

        model.getListaClientes().limpiar();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            boolean esHeader = true;
            while ((linea = br.readLine()) != null) {
                if (esHeader) { esHeader = false; continue; }
                if (linea.isBlank()) continue;

                String[] partes = linea.split(SEPARADOR, -1);
                if (partes.length < 6) continue;

                String cedula = partes[0].trim();
                if (!cedula.startsWith("17")) continue;

                Cliente c = new Cliente();
                c.setCedula(cedula);
                c.setNombre(partes[1].trim());
                c.setApellido(partes[2].trim());
                c.setEmail(partes[3].trim());
                c.setTelefono(partes[4].trim());
                c.setFechaRegistro(DateUtils.parse(partes[5]));

                model.getListaClientes().registrarCliente(c);
            }
            int total = model.getListaClientes().getTotalClientes();
            System.out.println("[CSV] Clientes cargados: " + total);
        } catch (IOException e) {
            System.err.println("[CSV] Error cargando clientes: " + e.getMessage());
        }
    }

    private static void cargarRepartidores(AppModel model) {
        File archivo = new File(ARCHIVO_REPARTIDORES);
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            boolean esHeader = true;
            while ((linea = br.readLine()) != null) {
                if (esHeader) { esHeader = false; continue; }
                if (linea.isBlank()) continue;

                String[] partes = linea.split(SEPARADOR, -1);
                if (partes.length < 6) continue;

                Repartidor r = new Repartidor();
                r.setCedula(partes[0].trim());
                r.setNombre(partes[1].trim());
                r.setApellido(partes[2].trim());
                r.setLicencia(partes[3].trim());
                try {
                    r.setEstado(EstadoRepartidor.valueOf(partes[4].trim()));
                } catch (IllegalArgumentException e) {
                    r.setEstado(EstadoRepartidor.ACTIVO);
                }
                r.setUltimaActualizacion(DateUtils.parse(partes[5]));
                
                if (partes.length >= 7) {
                    String placa = partes[6].trim();
                    if (!placa.isEmpty()) {
                        Vehiculo v = model.getListaVehiculos().buscarPorPlaca(placa);
                        r.setVehiculoAsignado(v);
                    }
                }

                model.getListaRepartidores().registrarRepartidor(r);
            }
            System.out.println("[CSV] Repartidores cargados: " + model.getListaRepartidores().getTotalRepartidores());
        } catch (IOException e) {
            System.err.println("[CSV] Error cargando repartidores: " + e.getMessage());
        }
    }

    private static void cargarEnvios(AppModel model) {
        File archivo = new File(ARCHIVO_ENVIOS);
        if (!archivo.exists()) return;

        int maxContador = 1000;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            boolean esHeader = true;
            while ((linea = br.readLine()) != null) {
                if (esHeader) { esHeader = false; continue; }
                if (linea.isBlank()) continue;

                String[] partes = linea.split(SEPARADOR, -1);
                if (partes.length < 7) continue;

                String codigoGuia = partes[0].trim();
                Cliente cliente = model.getListaClientes().buscarPorCedula(partes[1].trim());
                if (cliente == null) continue;

                Envio e = new Envio();
                e.setCodigoGuia(codigoGuia);
                e.setCliente(cliente);
                e.setDestino(partes[2].trim());
                try {
                    e.setPeso(Double.parseDouble(partes[3].trim()));
                } catch (NumberFormatException ex) {
                    e.setPeso(0.0);
                }
                try {
                    e.setEstado(EstadoEnvio.valueOf(partes[4].trim()));
                } catch (IllegalArgumentException ex) {
                    e.setEstado(EstadoEnvio.REGISTRADO);
                }
                e.setFechaCreacion(DateUtils.parse(partes[5]));
                e.setFechaEntrega(DateUtils.parse(partes[6]));

                // Cargar parroquiaDestino y referenciaDestino (columnas 7 y 8, opcionales)
                if (partes.length >= 8) {
                    e.setParroquiaDestino(partes[7].trim());
                }
                if (partes.length >= 9) {
                    e.setReferenciaDestino(partes[8].trim());
                }

                model.getCola().encolar(e);

                // Actualizar contador
                String numStr = codigoGuia.replace("GT-", "");
                try {
                    int num = Integer.parseInt(numStr);
                    if (num >= maxContador) maxContador = num + 1;
                } catch (NumberFormatException ignored) {}
            }
            Envio.setContadorGuias(maxContador);
            int total = model.getCola().listarTodos().size();
            System.out.println("[CSV] Envios cargados: " + total);
        } catch (IOException e) {
            System.err.println("[CSV] Error cargando envios: " + e.getMessage());
        }
    }

    private static void cargarPaquetes(AppModel model) {
        File archivo = new File(ARCHIVO_PAQUETES);
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            boolean esHeader = true;
            while ((linea = br.readLine()) != null) {
                if (esHeader) { esHeader = false; continue; }
                if (linea.isBlank()) continue;

                String[] partes = linea.split(SEPARADOR, -1);
                if (partes.length < 5) continue;

                Paquete p = new Paquete();
                p.setCodigoGuia(partes[0].trim());
                p.setDescripcion(partes[1].trim());
                try {
                    p.setPeso(Double.parseDouble(partes[2].trim()));
                } catch (NumberFormatException ex) {
                    p.setPeso(0.0);
                }
                p.setTipoManejo(partes[3].trim());
                p.setFechaRegistro(DateUtils.parse(partes[4]));

                model.getMapa().registrar(p.getCodigoGuia(), p);
            }
            System.out.println("[CSV] Paquetes cargados: " + model.getMapa().getTotalPaquetes());
        } catch (IOException e) {
            System.err.println("[CSV] Error cargando paquetes: " + e.getMessage());
        }
    }

    private static void cargarIntentosFallidos(AppModel model) {
        File archivo = new File(ARCHIVO_INTENTOS);
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            boolean esHeader = true;
            while ((linea = br.readLine()) != null) {
                if (esHeader) { esHeader = false; continue; }
                if (linea.isBlank()) continue;

                String[] partes = linea.split(SEPARADOR, -1);
                if (partes.length < 4) continue;

                IntentoFallido intento = new IntentoFallido();
                intento.setCodigoGuia(partes[0].trim());
                intento.setMotivo(partes[1].trim());
                intento.setFecha(DateUtils.parse(partes[2]));
                intento.setNotas(partes[3].trim());

                model.getPila().apilar(intento);
            }
            int total = model.getPila().getTamaño();
            System.out.println("[CSV] Intentos fallidos cargados: " + total);
        } catch (IOException e) {
            System.err.println("[CSV] Error cargando intentos fallidos: " + e.getMessage());
        }
    }

    // ==================== GUARDADO ====================

    private static void guardarClientes(AppModel model) {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(ARCHIVO_CLIENTES), StandardCharsets.UTF_8))) {
            bw.write("cedula;nombre;apellido;email;telefono;fechaRegistro");
            bw.newLine();
            for (Cliente c : model.getListaClientes().listarClientes()) {
                bw.write(String.join(SEPARADOR,
                        c.getCedula(),
                        c.getNombre(),
                        c.getApellido(),
                        c.getEmail(),
                        c.getTelefono(),
                        DateUtils.format(c.getFechaRegistro())));
                bw.newLine();
            }
            System.out.println("[CSV] Clientes guardados: " + model.getListaClientes().getTotalClientes());
        } catch (IOException e) {
            System.err.println("[CSV] Error guardando clientes: " + e.getMessage());
        }
    }

    private static void guardarRepartidores(AppModel model) {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(ARCHIVO_REPARTIDORES), StandardCharsets.UTF_8))) {
            bw.write("cedula;nombre;apellido;licencia;estado;ultimaActualizacion;placaVehiculo");
            bw.newLine();
            for (Repartidor r : model.getListaRepartidores().listarRepartidores()) {
                String placa = r.getVehiculoAsignado() != null ? r.getVehiculoAsignado().getPlaca() : "";
                bw.write(String.join(SEPARADOR,
                        r.getCedula(),
                        r.getNombre(),
                        r.getApellido(),
                        r.getLicencia(),
                        r.getEstado().toString(),
                        DateUtils.format(r.getUltimaActualizacion()),
                        placa));
                bw.newLine();
            }
            System.out.println("[CSV] Repartidores guardados: " + model.getListaRepartidores().getTotalRepartidores());
        } catch (IOException e) {
            System.err.println("[CSV] Error guardando repartidores: " + e.getMessage());
        }
    }

    private static void guardarEnvios(AppModel model) {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(ARCHIVO_ENVIOS), StandardCharsets.UTF_8))) {
            bw.write("codigoGuia;cedulaCliente;destino;peso;estado;fechaCreacion;fechaEntrega;parroquiaDestino;referenciaDestino");
            bw.newLine();
            for (Envio e : model.getCola().listarTodos()) {
                bw.write(String.join(SEPARADOR,
                        e.getCodigoGuia(),
                        e.getCliente() != null ? e.getCliente().getCedula() : "",
                        e.getDestino(),
                        String.valueOf(e.getPeso()),
                        e.getEstado().toString(),
                        DateUtils.format(e.getFechaCreacion()),
                        DateUtils.format(e.getFechaEntrega()),
                        e.getParroquiaDestino() != null ? e.getParroquiaDestino() : "",
                        e.getReferenciaDestino() != null ? e.getReferenciaDestino() : ""));
                bw.newLine();
            }
            int total = model.getCola().listarTodos().size();
            System.out.println("[CSV] Envios guardados: " + total);
        } catch (IOException e) {
            System.err.println("[CSV] Error guardando envios: " + e.getMessage());
        }
    }

    private static void guardarPaquetes(AppModel model) {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(ARCHIVO_PAQUETES), StandardCharsets.UTF_8))) {
            bw.write("codigoGuia;descripcion;peso;tipoManejo;fechaRegistro");
            bw.newLine();
            for (Paquete p : model.getMapa().listarTodos()) {
                bw.write(String.join(SEPARADOR,
                        p.getCodigoGuia(),
                        p.getDescripcion(),
                        String.valueOf(p.getPeso()),
                        p.getTipoManejo(),
                        DateUtils.format(p.getFechaRegistro())));
                bw.newLine();
            }
            System.out.println("[CSV] Paquetes guardados: " + model.getMapa().getTotalPaquetes());
        } catch (IOException e) {
            System.err.println("[CSV] Error guardando paquetes: " + e.getMessage());
        }
    }

    private static void guardarIntentosFallidos(AppModel model) {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(ARCHIVO_INTENTOS), StandardCharsets.UTF_8))) {
            bw.write("codigoGuia;motivo;fecha;notas");
            bw.newLine();
            java.util.List<IntentoFallido> todos = model.getPila().obtenerTodos();
            for (IntentoFallido f : todos) {
                bw.write(String.join(SEPARADOR,
                        f.getCodigoGuia(),
                        f.getMotivo(),
                        DateUtils.format(f.getFecha()),
                        f.getNotas()));
                bw.newLine();
            }
            System.out.println("[CSV] Intentos fallidos guardados: " + todos.size());
        } catch (IOException e) {
            System.err.println("[CSV] Error guardando intentos fallidos: " + e.getMessage());
        }
    }

    private static void cargarUsuarios(AppModel model) {
        File archivo = new File(ARCHIVO_USUARIOS);
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            boolean esHeader = true;
            while ((linea = br.readLine()) != null) {
                if (esHeader) { esHeader = false; continue; }
                if (linea.isBlank()) continue;

                String[] partes = linea.split(SEPARADOR, -1);
                if (partes.length < 4) continue;

                Usuario u = new Usuario();
                u.setUsername(partes[0].trim());
                u.setPassword(partes[1].trim());
                try {
                    u.setRol(Rol.valueOf(partes[2].trim()));
                } catch (IllegalArgumentException e) {
                    u.setRol(Rol.CLIENTE);
                }
                u.setCedulaAsociada(partes[3].trim());

                model.getListaUsuarios().registrarUsuario(u);
            }
            System.out.println("[CSV] Usuarios cargados: " + model.getListaUsuarios().getTotalUsuarios());
        } catch (IOException e) {
            System.err.println("[CSV] Error cargando usuarios: " + e.getMessage());
        }
    }

    private static void guardarUsuarios(AppModel model) {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(ARCHIVO_USUARIOS), StandardCharsets.UTF_8))) {
            bw.write("username;password;rol;cedulaAsociada");
            bw.newLine();
            for (Usuario u : model.getListaUsuarios().listarUsuarios()) {
                bw.write(String.join(SEPARADOR,
                        u.getUsername(),
                        u.getPassword(),
                        u.getRol().toString(),
                        u.getCedulaAsociada()));
                bw.newLine();
            }
            System.out.println("[CSV] Usuarios guardados: " + model.getListaUsuarios().getTotalUsuarios());
        } catch (IOException e) {
            System.err.println("[CSV] Error guardando usuarios: " + e.getMessage());
        }
    }

    private static void cargarNotificaciones(AppModel model) {
        File archivo = new File(ARCHIVO_NOTIFICACIONES);
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            boolean esHeader = true;
            while ((linea = br.readLine()) != null) {
                if (esHeader) { esHeader = false; continue; }
                if (linea.isBlank()) continue;

                String[] partes = linea.split(SEPARADOR, -1);
                if (partes.length < 4) continue;

                Notificacion n = new Notificacion();
                n.setCodigoGuia(partes[0].trim());
                n.setClienteCedula(partes[1].trim());
                n.setMensaje(partes[2].trim());
                n.setFecha(DateUtils.parse(partes[3].trim()));
                if (partes.length >= 5) {
                    n.setLeido(Boolean.parseBoolean(partes[4].trim()));
                }

                model.getListaNotificaciones().agregarNotificacion(n);
            }
            System.out.println("[CSV] Notificaciones cargadas: " + model.getListaNotificaciones().obtenerTodas().size());
        } catch (IOException e) {
            System.err.println("[CSV] Error cargando notificaciones: " + e.getMessage());
        }
    }

    private static void guardarNotificaciones(AppModel model) {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(ARCHIVO_NOTIFICACIONES), StandardCharsets.UTF_8))) {
            bw.write("codigoGuia;clienteCedula;mensaje;fecha;leido");
            bw.newLine();
            for (Notificacion n : model.getListaNotificaciones().obtenerTodas()) {
                bw.write(String.join(SEPARADOR,
                        n.getCodigoGuia(),
                        n.getClienteCedula(),
                        n.getMensaje(),
                        DateUtils.format(n.getFecha()),
                        String.valueOf(n.isLeido())));
                bw.newLine();
            }
            System.out.println("[CSV] Notificaciones guardadas: " + model.getListaNotificaciones().obtenerTodas().size());
        } catch (IOException e) {
            System.err.println("[CSV] Error guardando notificaciones: " + e.getMessage());
        }
    }
    private static void cargarVehiculos(AppModel model) {
        File archivo = new File(ARCHIVO_VEHICULOS);
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {
            String linea;
            boolean esHeader = true;
            while ((linea = br.readLine()) != null) {
                if (esHeader) { esHeader = false; continue; }
                if (linea.isBlank()) continue;

                String[] partes = linea.split(SEPARADOR, -1);
                if (partes.length < 6) continue;

                Vehiculo v = new Vehiculo();
                v.setPlaca(partes[0].trim());
                v.setTipo(partes[1].trim());
                v.setModelo(partes[2].trim());
                try {
                    v.setKilometraje(Double.parseDouble(partes[3].trim()));
                } catch (NumberFormatException e) {
                    v.setKilometraje(0);
                }
                v.setFechaMantenimiento(DateUtils.parse(partes[4].trim()));
                try {
                    v.setEstado(EstadoVehiculo.valueOf(partes[5].trim()));
                } catch (IllegalArgumentException e) {
                    v.setEstado(EstadoVehiculo.ACTIVO);
                }
                model.getListaVehiculos().registrarVehiculo(v);
            }
            System.out.println("[CSV] Vehiculos cargados: " + model.getListaVehiculos().listarVehiculos().size());
        } catch (IOException e) {
            System.err.println("[CSV] Error cargando vehiculos: " + e.getMessage());
        }
    }

    private static void guardarVehiculos(AppModel model) {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(ARCHIVO_VEHICULOS), StandardCharsets.UTF_8))) {
            bw.write("placa;tipo;modelo;kilometraje;fechaMantenimiento;estado");
            bw.newLine();
            for (Vehiculo v : model.getListaVehiculos().listarVehiculos()) {
                bw.write(String.join(SEPARADOR,
                        v.getPlaca(),
                        v.getTipo(),
                        v.getModelo(),
                        String.valueOf(v.getKilometraje()),
                        DateUtils.format(v.getFechaMantenimiento()),
                        v.getEstado().toString()));
                bw.newLine();
            }
            System.out.println("[CSV] Vehiculos guardados: " + model.getListaVehiculos().listarVehiculos().size());
        } catch (IOException e) {
            System.err.println("[CSV] Error guardando vehiculos: " + e.getMessage());
        }
    }
}
