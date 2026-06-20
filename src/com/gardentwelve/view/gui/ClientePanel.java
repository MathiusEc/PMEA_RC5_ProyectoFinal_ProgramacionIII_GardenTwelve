package com.gardentwelve.view.gui;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Cliente;
import com.gardentwelve.view.gui.components.ConfirmationDialog;
import com.gardentwelve.view.gui.components.EntityFormDialog;
import com.gardentwelve.view.gui.components.EntityTable;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import java.awt.*;

public class ClientePanel extends JPanel {

    private final AppModel model;
    private final EntityTable tabla;
    private Runnable onSave;

    public void setOnSave(Runnable onSave) { this.onSave = onSave; }

    private void guardar() { if (onSave != null) onSave.run(); }

    public ClientePanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Gestion de Clientes");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        tabla = new EntityTable(new String[]{"Cedula", "Nombre", "Email", "Telefono"});
        tabla.agregarBoton("Agregar", this::agregarCliente);
        tabla.agregarBoton("Editar", this::editarCliente);
        tabla.agregarBoton("Eliminar", this::eliminarCliente);
        tabla.setOnRefrescar(this::actualizarTabla);

        add(tabla, BorderLayout.CENTER);
        actualizarTabla();
    }

    private void agregarCliente() {
        EntityFormDialog.FieldDef[] campos = {
                new EntityFormDialog.FieldDef("Cedula", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Nombre", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Apellido", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Email", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Telefono", EntityFormDialog.TipoCampo.TEXT)
        };

        EntityFormDialog.Resultado r = EntityFormDialog.mostrar(this, "Registrar Cliente", campos);
        if (r != null && r.aceptado) {
            try {
                Cliente cliente = new Cliente(
                        r.valores.get("Cedula"),
                        r.valores.get("Nombre"),
                        r.valores.get("Apellido"),
                        r.valores.get("Email"),
                        r.valores.get("Telefono"));
                cliente.validar();
                model.getListaClientes().registrarCliente(cliente);
                actualizarTabla();
                guardar();
                ToastNotification.mostrar(this, "Cliente registrado", ToastNotification.Tipo.SUCCESS);
            } catch (IllegalArgumentException e) {
                ToastNotification.mostrar(this, e.getMessage(), ToastNotification.Tipo.ERROR);
            }
        }
    }

    private void editarCliente() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un cliente", ToastNotification.Tipo.WARNING);
            return;
        }

        String cedula = (String) tabla.getValor(fila, 0);
        Cliente cliente = model.getListaClientes().buscarPorCedula(cedula);
        if (cliente == null) return;

        EntityFormDialog.FieldDef[] campos = {
                new EntityFormDialog.FieldDef("Nombre", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Apellido", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Email", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Telefono", EntityFormDialog.TipoCampo.TEXT)
        };

        java.util.Map<String, String> preCargar = new java.util.LinkedHashMap<>();
        preCargar.put("Nombre", cliente.getNombre());
        preCargar.put("Apellido", cliente.getApellido());
        preCargar.put("Email", cliente.getEmail());
        preCargar.put("Telefono", cliente.getTelefono());

        EntityFormDialog.Resultado r = EntityFormDialog.mostrar(this, "Editar Cliente", campos, preCargar);
        if (r != null && r.aceptado) {
            cliente.setNombre(r.valores.get("Nombre"));
            cliente.setApellido(r.valores.get("Apellido"));
            cliente.setEmail(r.valores.get("Email"));
            cliente.setTelefono(r.valores.get("Telefono"));
            actualizarTabla();
            guardar();
            ToastNotification.mostrar(this, "Cliente actualizado", ToastNotification.Tipo.SUCCESS);
        }
    }

    private void eliminarCliente() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un cliente", ToastNotification.Tipo.WARNING);
            return;
        }

        String cedula = (String) tabla.getValor(fila, 0);
        String nombre = (String) tabla.getValor(fila, 1);

        if (ConfirmationDialog.confirmarEliminacion(this, "al cliente " + nombre)) {
            model.getListaClientes().eliminarCliente(cedula);
            actualizarTabla();
            guardar();
            ToastNotification.mostrar(this, "Cliente eliminado", ToastNotification.Tipo.SUCCESS);
        }
    }

    public void actualizarTabla() {
        tabla.limpiar();
        for (Cliente c : model.getListaClientes().listarClientes()) {
            tabla.agregarFila(new Object[]{
                    c.getCedula(),
                    c.getNombre() + " " + c.getApellido(),
                    c.getEmail(),
                    c.getTelefono()
            });
        }
    }
}
