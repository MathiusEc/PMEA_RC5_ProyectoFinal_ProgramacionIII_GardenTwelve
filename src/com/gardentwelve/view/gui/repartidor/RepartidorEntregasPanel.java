package com.gardentwelve.view.gui.repartidor;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.IntentoFallido;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.view.gui.components.EntityTable;
import com.gardentwelve.view.gui.components.GardenButton;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class RepartidorEntregasPanel extends JPanel {

    private final AppModel model;
    private final Repartidor repartidor;
    private final EntityTable tabla;
    private Runnable onSave;
    private final Map<String, String> otpGenerados = new HashMap<>();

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

        mostrarDialogoOTP(envio);
    }

    private void mostrarDialogoOTP(Envio envio) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
                "Verificacion de Entrega", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.getContentPane().setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Verificacion OTP - Entrega");
        titulo.setFont(GardenTheme.FONT_BOLD);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        titulo.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblGuia = new JLabel("Guia: " + envio.getCodigoGuia() + "  |  Destino: " + envio.getDestino());
        lblGuia.setFont(GardenTheme.FONT_REGULAR);
        lblGuia.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        lblGuia.setAlignmentX(LEFT_ALIGNMENT);

        panel.add(titulo);
        panel.add(Box.createVerticalStrut(8));
        panel.add(lblGuia);
        panel.add(Box.createVerticalStrut(20));

        JPanel otpPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        otpPanel.setOpaque(false);
        otpPanel.setAlignmentX(LEFT_ALIGNMENT);

        GardenButton btnGenerar = new GardenButton("Generar OTP");
        btnGenerar.setPreferredSize(new Dimension(160, 35));

        JLabel lblOtp = new JLabel(" ");
        lblOtp.setFont(GardenTheme.FONT_LARGE_NUMBER);
        lblOtp.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);

        btnGenerar.addActionListener(e -> {
            String otp = String.format("%04d", new Random().nextInt(10000));
            otpGenerados.put(envio.getCodigoGuia(), otp);
            lblOtp.setText(otp);
        });

        otpPanel.add(btnGenerar);
        otpPanel.add(Box.createHorizontalStrut(15));
        otpPanel.add(lblOtp);
        panel.add(otpPanel);
        panel.add(Box.createVerticalStrut(20));

        JPanel pinPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        pinPanel.setOpaque(false);
        pinPanel.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblPin = new JLabel("PIN del cliente:");
        lblPin.setFont(GardenTheme.FONT_BOLD);
        lblPin.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        JPasswordField txtPin = new JPasswordField(10);
        txtPin.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        txtPin.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        txtPin.setCaretColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        txtPin.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));

        pinPanel.add(lblPin);
        pinPanel.add(txtPin);
        panel.add(pinPanel);
        panel.add(Box.createVerticalStrut(25));

        JLabel lblResultado = new JLabel(" ");
        lblResultado.setFont(GardenTheme.FONT_BOLD);
        lblResultado.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        lblResultado.setAlignmentX(LEFT_ALIGNMENT);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnPanel.setOpaque(false);
        btnPanel.setAlignmentX(LEFT_ALIGNMENT);

        GardenButton btnVerificar = new GardenButton("Verificar y Entregar");
        btnVerificar.setPreferredSize(new Dimension(200, 40));
        btnVerificar.addActionListener(e -> {
            String pinIngresado = new String(txtPin.getPassword()).trim();
            String pinEsperado = otpGenerados.get(envio.getCodigoGuia());

            if (pinEsperado == null) {
                lblResultado.setText("Primero genere un OTP");
                lblResultado.setForeground(GardenTheme.COLOR_ALERTA);
                return;
            }

            if (pinEsperado.equals(pinIngresado)) {
                envio.setEstado(EstadoEnvio.ENTREGADO);
                envio.setFechaEntrega(java.time.LocalDateTime.now());
                envio.setRepartidor(repartidor);
                otpGenerados.remove(envio.getCodigoGuia());
                actualizar();
                guardar();
                dialog.dispose();
                ToastNotification.mostrar(this, "Envio " + envio.getCodigoGuia() + " verificado y entregado",
                        ToastNotification.Tipo.SUCCESS);
            } else {
                lblResultado.setText("PIN incorrecto. Intente de nuevo.");
                lblResultado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
                txtPin.setText("");
            }
        });

        GardenButton btnCancelar = new GardenButton("Cancelar", true);
        btnCancelar.setPreferredSize(new Dimension(120, 40));
        btnCancelar.addActionListener(e -> dialog.dispose());

        btnPanel.add(btnVerificar);
        btnPanel.add(btnCancelar);
        panel.add(btnPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(lblResultado);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.pack();
        dialog.setMinimumSize(new Dimension(480, 320));
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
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

        mostrarDialogoMotivo(envio);
    }

    private void mostrarDialogoMotivo(Envio envio) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
                "Intento Fallido", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.getContentPane().setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Registrar Intento Fallido");
        titulo.setFont(GardenTheme.FONT_BOLD);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        titulo.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblGuia = new JLabel("Guia: " + envio.getCodigoGuia());
        lblGuia.setFont(GardenTheme.FONT_REGULAR);
        lblGuia.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        lblGuia.setAlignmentX(LEFT_ALIGNMENT);

        panel.add(titulo);
        panel.add(Box.createVerticalStrut(8));
        panel.add(lblGuia);
        panel.add(Box.createVerticalStrut(20));

        JLabel lblMotivo = new JLabel("Motivo del fallo:");
        lblMotivo.setFont(GardenTheme.FONT_BOLD);
        lblMotivo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        lblMotivo.setAlignmentX(LEFT_ALIGNMENT);

        JTextField txtMotivo = new JTextField();
        txtMotivo.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        txtMotivo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        txtMotivo.setCaretColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        txtMotivo.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        txtMotivo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        txtMotivo.setAlignmentX(LEFT_ALIGNMENT);

        panel.add(lblMotivo);
        panel.add(Box.createVerticalStrut(6));
        panel.add(txtMotivo);
        panel.add(Box.createVerticalStrut(15));

        JLabel lblNotas = new JLabel("Notas adicionales (opcional):");
        lblNotas.setFont(GardenTheme.FONT_BOLD);
        lblNotas.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        lblNotas.setAlignmentX(LEFT_ALIGNMENT);

        JTextField txtNotas = new JTextField();
        txtNotas.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        txtNotas.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        txtNotas.setCaretColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        txtNotas.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        txtNotas.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        txtNotas.setAlignmentX(LEFT_ALIGNMENT);

        panel.add(lblNotas);
        panel.add(Box.createVerticalStrut(6));
        panel.add(txtNotas);
        panel.add(Box.createVerticalStrut(25));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnPanel.setOpaque(false);
        btnPanel.setAlignmentX(LEFT_ALIGNMENT);

        GardenButton btnRegistrar = new GardenButton("Registrar Fallo", true);
        btnRegistrar.setPreferredSize(new Dimension(180, 40));
        btnRegistrar.addActionListener(e -> {
            String motivo = txtMotivo.getText().trim();
            if (motivo.isEmpty()) {
                ToastNotification.mostrar(this, "Ingrese un motivo", ToastNotification.Tipo.WARNING);
                return;
            }
            String notas = txtNotas.getText().trim();
            envio.setEstado(EstadoEnvio.FALLIDO);
            IntentoFallido intento = new IntentoFallido(
                    envio.getCodigoGuia(), motivo, notas.isEmpty() ? "Registrado desde app del repartidor" : notas);
            model.getPila().apilar(intento);
            actualizar();
            guardar();
            dialog.dispose();
            ToastNotification.mostrar(this, "Intento fallido registrado", ToastNotification.Tipo.WARNING);
        });

        GardenButton btnCancelar = new GardenButton("Cancelar");
        btnCancelar.setPreferredSize(new Dimension(120, 40));
        btnCancelar.addActionListener(e -> dialog.dispose());

        btnPanel.add(btnRegistrar);
        btnPanel.add(btnCancelar);
        panel.add(btnPanel);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.pack();
        dialog.setMinimumSize(new Dimension(420, 280));
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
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
