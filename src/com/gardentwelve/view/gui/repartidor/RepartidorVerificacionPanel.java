package com.gardentwelve.view.gui.repartidor;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import java.util.Random;

public class RepartidorVerificacionPanel extends JPanel {

    private final AppModel model;
    private final Repartidor repartidor;
    private JComboBox<String> cmbEnvios;
    private JPasswordField txtPin;
    private JLabel lblResultado;
    private java.util.Map<String, String> otpGenerados = new java.util.HashMap<>();

    public RepartidorVerificacionPanel(AppModel model, Repartidor repartidor) {
        this.model = model;
        this.repartidor = repartidor;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Verificacion en Dos Pasos (OTP)");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);

        GardenCard verificarCard = new GardenCard(15);
        verificarCard.setLayout(new BoxLayout(verificarCard, BoxLayout.Y_AXIS));
        verificarCard.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        verificarCard.setMaximumSize(new Dimension(600, 300));

        JLabel instruccion = new JLabel("Seleccione un envio e ingrese el PIN de entrega");
        instruccion.setFont(GardenTheme.FONT_SUBTITLE);
        instruccion.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        instruccion.setAlignmentX(LEFT_ALIGNMENT);

        JPanel selectorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        selectorPanel.setOpaque(false);
        selectorPanel.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblEnvio = new JLabel("Envio:");
        lblEnvio.setFont(GardenTheme.FONT_BOLD);
        lblEnvio.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        cmbEnvios = new JComboBox<>();
        cmbEnvios.setPreferredSize(new Dimension(250, 30));
        cmbEnvios.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        cmbEnvios.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        selectorPanel.add(lblEnvio);
        selectorPanel.add(cmbEnvios);

        JPanel pinPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        pinPanel.setOpaque(false);
        pinPanel.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblPin = new JLabel("PIN:");
        lblPin.setFont(GardenTheme.FONT_BOLD);
        lblPin.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        txtPin = new JPasswordField(10);
        txtPin.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        txtPin.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        txtPin.setCaretColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        txtPin.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));

        pinPanel.add(lblPin);
        pinPanel.add(txtPin);

        com.gardentwelve.view.gui.components.GardenButton btnVerificar =
                new com.gardentwelve.view.gui.components.GardenButton("Verificar PIN");
        btnVerificar.setPreferredSize(new Dimension(200, 40));
        btnVerificar.setAlignmentX(LEFT_ALIGNMENT);
        btnVerificar.addActionListener(e -> verificarPin());

        com.gardentwelve.view.gui.components.GardenButton btnGenerar =
                new com.gardentwelve.view.gui.components.GardenButton("Generar Nuevo OTP", true);
        btnGenerar.setPreferredSize(new Dimension(200, 40));
        btnGenerar.setAlignmentX(LEFT_ALIGNMENT);
        btnGenerar.addActionListener(e -> generarOtp());

        lblResultado = new JLabel(" ");
        lblResultado.setFont(GardenTheme.FONT_BOLD);
        lblResultado.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        lblResultado.setAlignmentX(LEFT_ALIGNMENT);

        verificarCard.add(instruccion);
        verificarCard.add(Box.createVerticalStrut(20));
        verificarCard.add(selectorPanel);
        verificarCard.add(Box.createVerticalStrut(15));
        verificarCard.add(pinPanel);
        verificarCard.add(Box.createVerticalStrut(20));
        verificarCard.add(btnVerificar);
        verificarCard.add(Box.createVerticalStrut(10));
        verificarCard.add(btnGenerar);
        verificarCard.add(Box.createVerticalStrut(15));
        verificarCard.add(lblResultado);

        contentPanel.add(verificarCard);
        add(contentPanel, BorderLayout.CENTER);

        actualizar();
    }

    private void generarOtp() {
        int index = cmbEnvios.getSelectedIndex();
        if (index < 0) return;

        String codigoGuia = (String) cmbEnvios.getItemAt(index);
        codigoGuia = codigoGuia.split(" - ")[0];

        String otp = String.format("%04d", new Random().nextInt(10000));
        otpGenerados.put(codigoGuia, otp);

        lblResultado.setText("Nuevo OTP generado para " + codigoGuia + ": " + otp);
        lblResultado.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
    }

    private void verificarPin() {
        int index = cmbEnvios.getSelectedIndex();
        if (index < 0) {
            lblResultado.setText("Seleccione un envio");
            lblResultado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
            return;
        }

        String codigoGuia = (String) cmbEnvios.getItemAt(index);
        codigoGuia = codigoGuia.split(" - ")[0];

        String pinIngresado = new String(txtPin.getPassword()).trim();
        String pinEsperado = otpGenerados.get(codigoGuia);

        if (pinEsperado == null) {
            lblResultado.setText("No hay OTP generado para este envio. Genere uno primero.");
            lblResultado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
            return;
        }

        if (pinEsperado.equals(pinIngresado)) {
            lblResultado.setText("PIN correcto. Entrega verificada.");
            lblResultado.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
            txtPin.setText("");

            Envio envio = buscarEnvio(codigoGuia);
            if (envio != null) {
                envio.setEstado(EstadoEnvio.ENTREGADO);
                envio.setFechaEntrega(java.time.LocalDateTime.now());
                model.guardarCSV();
            }
        } else {
            lblResultado.setText("PIN incorrecto. Intente nuevamente.");
            lblResultado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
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
        cmbEnvios.removeAllItems();
        List<Envio> envios = obtenerEnviosAsignados();
        for (Envio e : envios) {
            cmbEnvios.addItem(e.getCodigoGuia() + " - " + e.getDestino());
        }
    }

    private List<Envio> obtenerEnviosAsignados() {
        List<Envio> asignados = new java.util.ArrayList<>();
        List<Envio> todosEnvios = model.getCola().listarTodos();

        if (repartidor == null) return asignados;

        for (Envio e : todosEnvios) {
            if (e.getRepartidor() != null && e.getRepartidor().getCedula().equals(repartidor.getCedula())) {
                asignados.add(e);
            }
        }

        if (asignados.isEmpty()) {
            for (Envio e : todosEnvios) {
                if (e.getEstado() == EstadoEnvio.EN_RUTA || e.getEstado() == EstadoEnvio.EN_DESPACHO) {
                    e.setRepartidor(repartidor);
                    asignados.add(e);
                    if (asignados.size() >= 3) break;
                }
            }
        }

        return asignados;
    }
}
