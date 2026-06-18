package com.gardentwelve.view.gui.repartidor;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.IntentoFallido;
import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.view.gui.components.EntityFormDialog;
import com.gardentwelve.view.gui.components.EntityTable;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.List;

public class RepartidorIntentosPanel extends JPanel {

    private final AppModel model;
    private final EntityTable tabla;
    private Runnable onSave;

    public void setOnSave(Runnable onSave) { this.onSave = onSave; }
    private void guardar() { if (onSave != null) onSave.run(); }

    public RepartidorIntentosPanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Registro de Intentos Fallidos");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        tabla = new EntityTable(new String[]{"Codigo Guia", "Motivo", "Fecha", "Notas"});
        tabla.agregarBoton("Registrar Intento", this::registrarIntento);
        tabla.agregarBoton("Ver Ultimo", this::verUltimo);
        tabla.setOnRefrescar(this::actualizarTabla);

        add(tabla, BorderLayout.CENTER);
        actualizarTabla();
    }

    private void registrarIntento() {
        EntityFormDialog.FieldDef[] campos = {
                new EntityFormDialog.FieldDef("Codigo Guia", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Motivo", EntityFormDialog.TipoCampo.TEXT),
                new EntityFormDialog.FieldDef("Notas", EntityFormDialog.TipoCampo.TEXT)
        };

        EntityFormDialog.Resultado r = EntityFormDialog.mostrar(this, "Registrar Intento Fallido", campos);
        if (r != null && r.aceptado) {
            IntentoFallido intento = new IntentoFallido(
                    r.valores.get("Codigo Guia"),
                    r.valores.get("Motivo"),
                    r.valores.get("Notas"));
            model.getPila().apilar(intento);
            actualizarTabla();
            guardar();
            ToastNotification.mostrar(this, "Intento fallido registrado", ToastNotification.Tipo.SUCCESS);
        }
    }

    private void verUltimo() {
        if (model.getPila().estaVacia()) {
            ToastNotification.mostrar(this, "No hay intentos fallidos registrados",
                    ToastNotification.Tipo.INFO);
            return;
        }

        IntentoFallido ultimo = model.getPila().verTope();
        String mensaje = "Guia: " + ultimo.getCodigoGuia()
                + "\nMotivo: " + ultimo.getMotivo()
                + "\nFecha: " + DateUtils.format(ultimo.getFecha())
                + "\nNotas: " + ultimo.getNotas();

        JOptionPane.showMessageDialog(this, mensaje, "Ultimo Intento Fallido",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void actualizarTabla() {
        tabla.limpiar();
        List<IntentoFallido> todos = model.getPila().obtenerTodos();
        Collections.reverse(todos);
        for (IntentoFallido f : todos) {
            tabla.agregarFila(new Object[]{
                    f.getCodigoGuia(),
                    f.getMotivo(),
                    DateUtils.format(f.getFecha()),
                    f.getNotas()
            });
        }
    }
}
