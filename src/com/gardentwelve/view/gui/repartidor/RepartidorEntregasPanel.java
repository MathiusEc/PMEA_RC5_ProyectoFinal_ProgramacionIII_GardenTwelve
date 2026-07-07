package com.gardentwelve.view.gui.repartidor;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.view.gui.components.EntityTable;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RepartidorEntregasPanel extends JPanel {

    private final AppModel model;
    private final Repartidor repartidor;
    private final EntityTable tabla;
    private Runnable onSave;

    public void setOnSave(Runnable onSave) { this.onSave = onSave; }
    private void guardar() { if (onSave != null) onSave.run(); }

    public RepartidorEntregasPanel(AppModel model, Repartidor repartidor) {
        this.model = model;
        this.repartidor = repartidor;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Mis Entregas Asignadas");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        tabla = new EntityTable(new String[]{"Guia", "Destino", "Peso", "Estado", "Fecha"});
        javax.swing.JButton btnEntregado = tabla.agregarBoton("Marcar Entregado", this::marcarEntregado);
        javax.swing.JButton btnFallido = tabla.agregarBoton("Marcar Fallido", this::marcarFallido);
        tabla.setOnRefrescar(this::actualizar);

        tabla.getTabla().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int fila = tabla.getFilaSeleccionada();
                if (fila >= 0) {
                    String estado = (String) tabla.getValor(fila, 3);
                    boolean deshabilitar = estado.equalsIgnoreCase(EstadoEnvio.ENTREGADO.getDescripcion()) ||
                                           estado.equalsIgnoreCase(EstadoEnvio.FALLIDO.getDescripcion());
                    btnEntregado.setEnabled(!deshabilitar);
                    btnFallido.setEnabled(!deshabilitar);
                } else {
                    btnEntregado.setEnabled(true);
                    btnFallido.setEnabled(true);
                }
            }
        });

        add(tabla, BorderLayout.CENTER);
        actualizar();
    }

    private void marcarEntregado() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un envio", ToastNotification.Tipo.WARNING);
            return;
        }

        String codigoGuia = (String) tabla.getValor(fila, 0);
        Envio envio = buscarEnvio(codigoGuia);
        if (envio == null) return;

        envio.setEstado(EstadoEnvio.ENTREGADO);
        envio.setFechaEntrega(java.time.LocalDateTime.now());
        envio.setRepartidor(repartidor);
        actualizar();
        guardar();
        ToastNotification.mostrar(this, "Envio " + codigoGuia + " marcado como entregado",
                ToastNotification.Tipo.SUCCESS);
    }

    private void marcarFallido() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un envio", ToastNotification.Tipo.WARNING);
            return;
        }

        String codigoGuia = (String) tabla.getValor(fila, 0);
        Envio envio = buscarEnvio(codigoGuia);
        if (envio == null) return;

        String motivo = JOptionPane.showInputDialog(this,
                "Motivo del intento fallido:", "Intento Fallido", JOptionPane.QUESTION_MESSAGE);

        if (motivo != null && !motivo.isEmpty()) {
            envio.setEstado(EstadoEnvio.FALLIDO);
            com.gardentwelve.model.IntentoFallido intento = new com.gardentwelve.model.IntentoFallido(
                    codigoGuia, motivo, "Registrado desde app del repartidor");
            model.getPila().apilar(intento);
            actualizar();
            guardar();
            ToastNotification.mostrar(this, "Intento fallido registrado", ToastNotification.Tipo.WARNING);
        }
    }

    private Envio buscarEnvio(String codigoGuia) {
        for (Envio e : model.getCola().listarTodos()) {
            if (e.getCodigoGuia().equals(codigoGuia)) {
                return e;
            }
        }
        return null;
    }

    public void actualizar() {
        tabla.limpiar();
        if (repartidor == null) return;

        autoAsignarEnvios();
        List<Envio> enviosAsignados = obtenerEnviosAsignados();
        for (Envio e : enviosAsignados) {
            tabla.agregarFila(new Object[]{
                    e.getCodigoGuia(),
                    e.getDestino(),
                    e.getPeso() + " kg",
                    e.getEstado().getDescripcion(),
                    DateUtils.format(e.getFechaCreacion())
            });
        }
    }

    private List<Envio> obtenerEnviosAsignados() {
        List<Envio> asignados = new java.util.ArrayList<>();
        List<Envio> todosEnvios = model.getCola().listarTodos();

        for (Envio e : todosEnvios) {
            if (e.getRepartidor() != null && e.getRepartidor().getCedula().equals(repartidor.getCedula())) {
                asignados.add(e);
            }
        }

        return asignados;
    }

    private void autoAsignarEnvios() {
        if (!obtenerEnviosAsignados().isEmpty()) return;

        List<Envio> todosEnvios = model.getCola().listarTodos();
        int asignados = 0;
        for (Envio e : todosEnvios) {
            if (e.getEstado() == EstadoEnvio.EN_RUTA || e.getEstado() == EstadoEnvio.EN_DESPACHO) {
                if (e.getRepartidor() == null) {
                    e.setRepartidor(repartidor);
                    asignados++;
                    if (asignados >= 3) break;
                }
            }
        }
    }
}
