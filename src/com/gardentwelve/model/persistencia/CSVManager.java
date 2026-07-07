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

    private static String safeFormat(java.time.LocalDateTime dateTime) {
        String formatted = DateUtils.format(dateTime);
        return formatted != null ? formatted : "";
    }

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

        if (model.getListaUsuarios().listarUsuarios().isEmpty()) {
            generarDatosQuito(model);
        }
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

    private static void generarDatosQuito(AppModel model) {
        // Usuarios base del sistema
        model.getListaUsuarios().registrarUsuario(new Usuario("admin", "admin123", Rol.ADMIN, ""));
        model.getListaUsuarios().registrarUsuario(new Usuario("cliente", "cliente123", Rol.CLIENTE, "1712345678"));
        model.getListaUsuarios().registrarUsuario(new Usuario("repartidor", "rep123", Rol.REPARTIDOR, "1798765432"));

        // Vehiculos de la flota
        Vehiculo v1 = new Vehiculo("PCX-1234", "Camioneta", "Toyota Hilux");
        Vehiculo v2 = new Vehiculo("UIO-5678", "Furgon", "Nissan Urvan");
        model.getListaVehiculos().registrarVehiculo(v1);
        model.getListaVehiculos().registrarVehiculo(v2);

        // Clientes de prueba
        Cliente c1 = new Cliente();
        c1.setCedula("1712345678");
        c1.setNombre("Juan");
        c1.setApellido("Perez");
        c1.setEmail("juan.perez@quito.com");
        c1.setTelefono("0991234567");
        model.getListaClientes().registrarCliente(c1);

        Cliente c2 = new Cliente();
        c2.setCedula("1756781234");
        c2.setNombre("Maria");
        c2.setApellido("Gomez");
        c2.setEmail("maria.gomez@quito.com");
        c2.setTelefono("0999876543");
        model.getListaClientes().registrarCliente(c2);

        // Repartidores de prueba
        Repartidor r1 = new Repartidor("1798765432", "Carlos", "Mena", "LIC-Q001");
        r1.setVehiculoAsignado(v1);
        model.getListaRepartidores().registrarRepartidor(r1);

        Repartidor r2 = new Repartidor("1745678912", "Ana", "Vargas", "LIC-Q002");
        r2.setVehiculoAsignado(v2);
        model.getListaRepartidores().registrarRepartidor(r2);

        // Paquetes y Envios de prueba con parroquias reales de Quito
        Paquete p1 = new Paquete("GT-1001", "Documentos legales", 1.5, "Normal");
        p1.setUrgencia("Alta");
        model.getMapa().registrar(p1.getCodigoGuia(), p1);
        Envio e1 = new Envio(c1, p1, "Jipijapa - Mall El Jardin");
        e1.setCodigoGuia("GT-1001");
        e1.setParroquiaDestino("Jipijapa");
        e1.setRepartidor(r1);
        e1.setEstado(EstadoEnvio.EN_RUTA);
        e1.setTiempoEstimado(15);
        e1.setDistancia(7.5);
        model.getCola().encolar(e1);

        Paquete p2 = new Paquete("GT-1002", "Electrodomesticos fragiles", 5.0, "Fragil");
        p2.setUrgencia("Media");
        model.getMapa().registrar(p2.getCodigoGuia(), p2);
        Envio e2 = new Envio(c2, p2, "San Juan - Mercado Central");
        e2.setCodigoGuia("GT-1002");
        e2.setParroquiaDestino("San Juan");
        e2.setEstado(EstadoEnvio.REGISTRADO);
        e2.setTiempoEstimado(22);
        e2.setDistancia(11.0);
        model.getCola().encolar(e2);

        Paquete p3 = new Paquete("GT-1003", "Indumentaria deportiva", 2.0, "Normal");
        p3.setUrgencia("Baja");
        model.getMapa().registrar(p3.getCodigoGuia(), p3);
        Envio e3 = new Envio(c1, p3, "Solanda - Av. Rodrigo de Chavez");
        e3.setCodigoGuia("GT-1003");
        e3.setParroquiaDestino("Solanda");
        e3.setEstado(EstadoEnvio.EN_DESPACHO);
        e3.setTiempoEstimado(35);
        e3.setDistancia(17.5);
        model.getCola().encolar(e3);

        Envio.setContadorGuias(1004);

        // Guardar toda la base generada
        guardar(model);
    }

    // ==================== CARGA ====================

    private static void cargarClientes(AppModel model) {
        File archivo = new File(ARCHIVO_CLIENTES);
        if (!archivo.exists()) return;

        model.getListaClientes().limpiar();
        java.util.Map<String, Cliente> unicos = new java.util.LinkedHashMap<>();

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

                unicos.put(c.getCedula(), c);
            }
            for (Cliente c : unicos.values()) {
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

        model.getListaRepartidores().limpiar();
        java.util.Map<String, Repartidor> unicos = new java.util.LinkedHashMap<>();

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

                unicos.put(r.getCedula(), r);
            }
            for (Repartidor r : unicos.values()) {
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

        model.getCola().limpiar();
        java.util.Map<String, Envio> unicos = new java.util.LinkedHashMap<>();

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

                unicos.put(e.getCodigoGuia(), e);

                // Actualizar contador
                String numStr = codigoGuia.replace("GT-", "");
                try {
                    int num = Integer.parseInt(numStr);
                    if (num >= maxContador) maxContador = num + 1;
                } catch (NumberFormatException ignored) {}
            }
            for (Envio e : unicos.values()) {
                model.getCola().encolar(e);
            }
            for (Envio e : unicos.values()) {
                if (e.getCodigoGuia() != null) {
                    Paquete p = model.getMapa().buscar(e.getCodigoGuia());
                    if (p != null) {
                        e.setPaquete(p);
                    }
                }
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

        model.getMapa().limpiar();
        java.util.Map<String, Paquete> unicos = new java.util.LinkedHashMap<>();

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
                if (partes.length >= 6 && !partes[5].isBlank()) {
                    p.setUrgencia(partes[5].trim());
                }

                unicos.put(p.getCodigoGuia(), p);
            }
            for (Paquete p : unicos.values()) {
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

        model.getPila().limpiar();
        java.util.Map<String, IntentoFallido> unicos = new java.util.LinkedHashMap<>();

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

                unicos.put(intento.getCodigoGuia() + "_" + intento.getFecha().toString(), intento);
            }
            for (IntentoFallido intento : unicos.values()) {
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
                        safeFormat(c.getFechaRegistro())));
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
                        safeFormat(r.getUltimaActualizacion()),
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
                        safeFormat(e.getFechaCreacion()),
                        safeFormat(e.getFechaEntrega()),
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
            bw.write("codigoGuia;descripcion;peso;tipoManejo;fechaRegistro;urgencia");
            bw.newLine();
            for (Paquete p : model.getMapa().listarTodos()) {
                bw.write(String.join(SEPARADOR,
                        p.getCodigoGuia(),
                        p.getDescripcion() != null ? p.getDescripcion() : "",
                        String.valueOf(p.getPeso()),
                        p.getTipoManejo() != null ? p.getTipoManejo() : "",
                        safeFormat(p.getFechaRegistro()),
                        p.getUrgencia() != null ? p.getUrgencia() : "Media"));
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
                        safeFormat(f.getFecha()),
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

        model.getListaUsuarios().limpiar();
        java.util.Map<String, Usuario> unicos = new java.util.LinkedHashMap<>();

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

                unicos.put(u.getUsername(), u);
            }
            for (Usuario u : unicos.values()) {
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

        model.getListaNotificaciones().limpiar();
        java.util.Map<String, Notificacion> unicos = new java.util.LinkedHashMap<>();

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

                unicos.put(n.getCodigoGuia() + "_" + n.getFecha().toString(), n);
            }
            for (Notificacion n : unicos.values()) {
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
                        safeFormat(n.getFecha()),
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

        model.getListaVehiculos().limpiar();
        java.util.Map<String, Vehiculo> unicos = new java.util.LinkedHashMap<>();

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
                unicos.put(v.getPlaca(), v);
            }
            for (Vehiculo v : unicos.values()) {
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
                        safeFormat(v.getFechaMantenimiento()),
                        v.getEstado().toString()));
                bw.newLine();
            }
            System.out.println("[CSV] Vehiculos guardados: " + model.getListaVehiculos().listarVehiculos().size());
        } catch (IOException e) {
            System.err.println("[CSV] Error guardando vehiculos: " + e.getMessage());
        }
    }
}
