package com.gardentwelve.view.gui;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.estructuras.NodoParroquia;
import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.view.gui.components.EntityTable;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class EnvioPanel extends JPanel {

    private final AppModel model;
    private final EntityTable tabla;
    private Runnable onSave;

    public void setOnSave(Runnable onSave) { this.onSave = onSave; }

    private void guardar() { if (onSave != null) onSave.run(); }

    public EnvioPanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Gestion de Envios (Cola FIFO)");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        tabla = new EntityTable(new String[]{"Codigo Guia", "Cliente", "Destino", "Parroquia", "Peso", "Estado", "Fecha"});
        tabla.agregarBoton("Despachar", this::despacharEnvio);
        tabla.agregarBoton("Ver Detalles", this::verDetalles);
        tabla.setOnRefrescar(this::actualizarTabla);

        add(tabla, BorderLayout.CENTER);
        actualizarTabla();
    }

    private void despacharEnvio() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un envio de la tabla para despachar",
                    ToastNotification.Tipo.WARNING);
            return;
        }

        String codigoGuia = (String) tabla.getValor(fila, 0);
        List<Envio> envios = model.getCola().listarTodos();
        Envio envio = null;
        for (Envio e : envios) {
            if (e.getCodigoGuia().equals(codigoGuia)) {
                envio = e;
                break;
            }
        }

        if (envio == null) {
            ToastNotification.mostrar(this, "Envio no encontrado",
                    ToastNotification.Tipo.ERROR);
            return;
        }

        if (envio.getEstado() != EstadoEnvio.REGISTRADO) {
            ToastNotification.mostrar(this, "Solo se pueden despachar envios en estado REGISTRADO",
                    ToastNotification.Tipo.WARNING);
            return;
        }

        envio.setEstado(EstadoEnvio.EN_DESPACHO);
        actualizarTabla();
        guardar();
        ToastNotification.mostrar(this, "Envio " + envio.getCodigoGuia() + " despachado a ruta",
                ToastNotification.Tipo.SUCCESS);
    }

    private void verDetalles() {
        int fila = tabla.getFilaSeleccionada();
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un envio", ToastNotification.Tipo.WARNING);
            return;
        }

        String codigoGuia = (String) tabla.getValor(fila, 0);
        List<Envio> envios = model.getCola().listarTodos();
        Envio envio = null;
        for (Envio e : envios) {
            if (e.getCodigoGuia().equals(codigoGuia)) {
                envio = e;
                break;
            }
        }

        if (envio == null) {
            ToastNotification.mostrar(this, "Envio no encontrado en la cola",
                    ToastNotification.Tipo.ERROR);
            return;
        }

        String parroquia = envio.getParroquiaDestino() != null && !envio.getParroquiaDestino().isEmpty()
                ? envio.getParroquiaDestino()
                : "N/A";
        String referencia = envio.getReferenciaDestino() != null && !envio.getReferenciaDestino().isEmpty()
                ? envio.getReferenciaDestino()
                : "N/A";

        String mensaje = "Guia: " + envio.getCodigoGuia()
                + "\nCliente: " + (envio.getCliente() != null
                    ? envio.getCliente().getNombre() + " " + envio.getCliente().getApellido() : "N/A")
                + "\nDestino: " + envio.getDestino()
                + "\nParroquia: " + parroquia
                + "\nReferencia: " + referencia
                + "\nPeso: " + envio.getPeso() + " kg"
                + "\nEstado: " + envio.getEstado().getDescripcion()
                + "\nFecha Creacion: " + DateUtils.format(envio.getFechaCreacion())
                + "\nFecha Entrega: " + (envio.getFechaEntrega() != null
                    ? DateUtils.format(envio.getFechaEntrega()) : "Pendiente");

        JOptionPane.showMessageDialog(this, mensaje, "Detalles del Envio " + codigoGuia,
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void actualizarTabla() {
        tabla.limpiar();
        for (Envio e : model.getCola().listarTodos()) {
            String nombreCliente = e.getCliente() != null
                    ? e.getCliente().getNombre() + " " + e.getCliente().getApellido() : "N/A";
            String parroquia = e.getParroquiaDestino() != null && !e.getParroquiaDestino().isEmpty()
                    ? e.getParroquiaDestino()
                    : "N/A";
            tabla.agregarFila(new Object[]{
                    e.getCodigoGuia(),
                    nombreCliente,
                    e.getDestino(),
                    parroquia,
                    e.getPeso() + " kg",
                    e.getEstado().getDescripcion(),
                    DateUtils.format(e.getFechaCreacion())
            });
        }
    }
}