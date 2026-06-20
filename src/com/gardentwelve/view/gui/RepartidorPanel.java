package com.gardentwelve.view.gui;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.EstadoRepartidor;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.view.gui.components.ConfirmationDialog;
import com.gardentwelve.view.gui.components.EntityFormDialog;
import com.gardentwelve.view.gui.components.EntityTable;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import java.awt.*;

public class RepartidorPanel extends JPanel {

    private final AppModel model;
    private final EntityTable tabla;
    private Runnable onSave;

    public void setOnSave(Runnable onSave) { this.onSave = onSave; }

    private void guardar() { if (onSave != null) onSave.run(); }

    public RepartidorPanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Gestion de Repartidores");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        tabla = new EntityTable(new String[]{"Cedula", "Nombre", "Licencia", "Estado"});
        tabla.agregarBoton("Agregar", this::agregarRepartidor);
        tabla.agregarBoton("Editar", this::editarRepartidor);
        tabla.agregarBoton("Cambiar Estado", this::cambiarEstado);
        tabla.agregarBoton("Eliminar", this::eliminarRepartidor);
        tabla.setOnRefrescar(this::actualizarTabla);

        add(tabla, BorderLayout.CENTER);
        actualizarTabla();
    }

    private void agregarRepartidor() {
        EntityFormDialog.FieldDef[] campos = {
                new EntityFormDialog.FieldDef("Cedula", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Nombre", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Apellido", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Licencia", EntityFormDialog.TipoCampo.TEXT)
        };

        EntityFormDialog.Resultado r = EntityFormDialog.mostrar(this, "Registrar Repartidor", campos);
        if (r != null && r.aceptado) {
            try {
                Repartidor repartidor = new Repartidor(
                        r.valores.get("Cedula"),
                        r.valores.get("Nombre"),
                        r.valores.get("Apellido"),
                        r.valores.get("Licencia"));
                repartidor.validar();
                model.getListaRepartidores().registrarRepartidor(repartidor);
                actualizarTabla();
                guardar();
                ToastNotification.mostrar(this, "Repartidor registrado", ToastNotification.Tipo.SUCCESS);
            } catch (IllegalArgumentException e) {
                ToastNotification.mostrar(this, e.getMessage(), ToastNotification.Tipo.ERROR);
            }
        }
    }

    private void editarRepartidor() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un repartidor", ToastNotification.Tipo.WARNING);
            return;
        }

        String cedula = (String) tabla.getValor(fila, 0);
        Repartidor repartidor = model.getListaRepartidores().buscarPorCedula(cedula);
        if (repartidor == null) return;

        EntityFormDialog.FieldDef[] campos = {
                new EntityFormDialog.FieldDef("Nombre", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Apellido", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Licencia", EntityFormDialog.TipoCampo.TEXT)
        };

        java.util.Map<String, String> preCargar = new java.util.LinkedHashMap<>();
        preCargar.put("Nombre", repartidor.getNombre());
        preCargar.put("Apellido", repartidor.getApellido());
        preCargar.put("Licencia", repartidor.getLicencia());

        EntityFormDialog.Resultado r = EntityFormDialog.mostrar(this, "Editar Repartidor", campos, preCargar);
        if (r != null && r.aceptado) {
            repartidor.setNombre(r.valores.get("Nombre"));
            repartidor.setApellido(r.valores.get("Apellido"));
            repartidor.setLicencia(r.valores.get("Licencia"));
            actualizarTabla();
            guardar();
            ToastNotification.mostrar(this, "Repartidor actualizado", ToastNotification.Tipo.SUCCESS);
        }
    }

    private void cambiarEstado() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un repartidor", ToastNotification.Tipo.WARNING);
            return;
        }

        String cedula = (String) tabla.getValor(fila, 0);
        Repartidor repartidor = model.getListaRepartidores().buscarPorCedula(cedula);
        if (repartidor == null) return;

        EntityFormDialog.FieldDef[] campos = {
                new EntityFormDialog.FieldDef("Estado", EntityFormDialog.TipoCampo.COMBO,
                        new String[]{"ACTIVO", "SUSPENDIDO", "INACTIVO"})
        };

        java.util.Map<String, String> preCargar = new java.util.LinkedHashMap<>();
        preCargar.put("Estado", repartidor.getEstado().toString());

        EntityFormDialog.Resultado r = EntityFormDialog.mostrar(this, "Cambiar Estado de Repartidor", campos, preCargar);
        if (r != null && r.aceptado) {
            try {
                EstadoRepartidor nuevoEstado = EstadoRepartidor.valueOf(r.valores.get("Estado"));
                repartidor.setEstado(nuevoEstado);
                actualizarTabla();
                guardar();
                ToastNotification.mostrar(this, "Estado actualizado a " + nuevoEstado.getDescripcion(),
                        ToastNotification.Tipo.SUCCESS);
            } catch (IllegalArgumentException e) {
                ToastNotification.mostrar(this, "Estado no valido", ToastNotification.Tipo.ERROR);
            }
        }
    }

    private void eliminarRepartidor() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un repartidor", ToastNotification.Tipo.WARNING);
            return;
        }

        String cedula = (String) tabla.getValor(fila, 0);
        String nombre = (String) tabla.getValor(fila, 1);

        if (ConfirmationDialog.confirmarEliminacion(this, "al repartidor " + nombre)) {
            model.getListaRepartidores().eliminarRepartidor(cedula);
            actualizarTabla();
            guardar();
            ToastNotification.mostrar(this, "Repartidor eliminado", ToastNotification.Tipo.SUCCESS);
        }
    }

    public void actualizarTabla() {
        tabla.limpiar();
        for (Repartidor r : model.getListaRepartidores().listarRepartidores()) {
            tabla.agregarFila(new Object[]{
                    r.getCedula(),
                    r.getNombre() + " " + r.getApellido(),
                    r.getLicencia(),
                    r.getEstado().getDescripcion()
            });
        }
    }
}
