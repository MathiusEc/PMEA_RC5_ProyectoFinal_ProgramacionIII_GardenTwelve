package com.gardentwelve.view.gui;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Paquete;
import com.gardentwelve.view.gui.components.ConfirmationDialog;
import com.gardentwelve.view.gui.components.EntityFormDialog;
import com.gardentwelve.view.gui.components.EntityTable;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import java.awt.*;

public class PaquetePanel extends JPanel {

    private final AppModel model;
    private final EntityTable tabla;
    private Runnable onSave;

    public void setOnSave(Runnable onSave) { this.onSave = onSave; }

    private void guardar() { if (onSave != null) onSave.run(); }

    public PaquetePanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Gestion de Paquetes");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        tabla = new EntityTable(new String[]{"Codigo Guia", "Descripcion", "Peso", "Tipo Manejo", "Urgencia", "Fecha"});
        tabla.agregarBoton("Registrar", this::registrarPaquete);
        tabla.agregarBoton("Eliminar", this::eliminarPaquete);
        tabla.setOnRefrescar(this::actualizarTabla);

        add(tabla, BorderLayout.CENTER);
        actualizarTabla();
    }

    private void registrarPaquete() {
        EntityFormDialog.FieldDef[] campos = {
                new EntityFormDialog.FieldDef("Codigo Guia", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Descripcion", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Peso", EntityFormDialog.TipoCampo.NUMBER),
                new EntityFormDialog.FieldDef("Tipo Manejo", EntityFormDialog.TipoCampo.COMBO,
                        new String[]{"Normal", "Fragil", "Prioridad"})
        };

        EntityFormDialog.Resultado r = EntityFormDialog.mostrar(this, "Registrar Paquete", campos);
        if (r != null && r.aceptado) {
            try {
                String codigoGuia = r.valores.get("Codigo Guia");
                if (model.getMapa().existe(codigoGuia)) {
                    ToastNotification.mostrar(this, "Ya existe un paquete con ese codigo",
                            ToastNotification.Tipo.ERROR);
                    return;
                }

                Paquete paquete = new Paquete(
                        codigoGuia,
                        r.valores.get("Descripcion"),
                        Double.parseDouble(r.valores.get("Peso")),
                        r.valores.get("Tipo Manejo"));
                paquete.validar();
                model.getMapa().registrar(codigoGuia, paquete);
                actualizarTabla();
                guardar();
                ToastNotification.mostrar(this, "Paquete registrado", ToastNotification.Tipo.SUCCESS);
            } catch (IllegalArgumentException e) {
                ToastNotification.mostrar(this, e.getMessage(), ToastNotification.Tipo.ERROR);
            }
        }
    }

    private void eliminarPaquete() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un paquete", ToastNotification.Tipo.WARNING);
            return;
        }

        String codigoGuia = (String) tabla.getValor(fila, 0);

        if (ConfirmationDialog.confirmarEliminacion(this, "el paquete " + codigoGuia)) {
            model.getMapa().eliminar(codigoGuia);
            actualizarTabla();
            guardar();
            ToastNotification.mostrar(this, "Paquete eliminado", ToastNotification.Tipo.SUCCESS);
        }
    }

    public void actualizarTabla() {
        tabla.limpiar();
        for (Paquete p : model.getMapa().listarTodos()) {
            tabla.agregarFila(new Object[]{
                    p.getCodigoGuia(),
                    p.getDescripcion() != null ? p.getDescripcion() : "",
                    p.getPeso() + " kg",
                    p.getTipoManejo() != null ? p.getTipoManejo() : "Normal",
                    p.getUrgencia() != null ? p.getUrgencia() : "Media",
                    p.getFechaRegistro() != null ? com.gardentwelve.model.util.DateUtils.format(p.getFechaRegistro()) : ""
            });
        }
    }
}
