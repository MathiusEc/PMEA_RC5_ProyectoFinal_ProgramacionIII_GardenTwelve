package com.gardentwelve.view.gui.cliente;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.controller.Dijkstra;
import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.Paquete;
import com.gardentwelve.model.estructuras.NodoParroquia;
import com.gardentwelve.view.gui.components.GardenButton;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ClientePedidoPanel extends JPanel {

    private final AppModel model;
    private final Cliente cliente;
    private JComboBox<String> cmbParroquia;
    private JComboBox<String> cmbUrgencia;
    private JTextField txtReferencia;
    private JTextField txtDescripcion;
    private JSpinner spnPeso;
    private JLabel lblInfo;
    private String[] parroquias;

    public ClientePedidoPanel(AppModel model, Cliente cliente) {
        this.model = model;
        this.cliente = cliente;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Nuevo Pedido");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        List<NodoParroquia> nodos = model.getGrafoParroquias().getTodosNodos();
        nodos.sort((a, b) -> a.getNombre().compareTo(b.getNombre()));
        parroquias = nodos.stream()
                .filter(n -> !n.getNombre().equals("Inaquito"))
                .map(NodoParroquia::getNombre)
                .toArray(String[]::new);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setFont(GardenTheme.FONT_BOLD);
        lblCliente.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.0;
        formPanel.add(lblCliente, gbc);

        String nombreCliente = cliente != null
                ? cliente.getNombre() + " " + cliente.getApellido() + " (" + cliente.getCedula() + ")"
                : "N/A";
        JLabel lblClienteVal = new JLabel(nombreCliente);
        lblClienteVal.setFont(GardenTheme.FONT_REGULAR);
        lblClienteVal.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(lblClienteVal, gbc);

        JLabel lblParroquia = new JLabel("Parroquia Destino:");
        lblParroquia.setFont(GardenTheme.FONT_BOLD);
        lblParroquia.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        formPanel.add(lblParroquia, gbc);

        cmbParroquia = new JComboBox<>(parroquias);
        cmbParroquia.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        cmbParroquia.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(cmbParroquia, gbc);

        JLabel lblReferencia = new JLabel("Punto de Referencia:");
        lblReferencia.setFont(GardenTheme.FONT_BOLD);
        lblReferencia.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.0;
        formPanel.add(lblReferencia, gbc);

        txtReferencia = crearCampoTexto();
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtReferencia, gbc);

        JLabel lblDescripcion = new JLabel("Descripcion del Paquete:");
        lblDescripcion.setFont(GardenTheme.FONT_BOLD);
        lblDescripcion.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.0;
        formPanel.add(lblDescripcion, gbc);

        txtDescripcion = crearCampoTexto();
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtDescripcion, gbc);

        JLabel lblPeso = new JLabel("Peso (kg):");
        lblPeso.setFont(GardenTheme.FONT_BOLD);
        lblPeso.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.0;
        formPanel.add(lblPeso, gbc);

        spnPeso = new JSpinner(new SpinnerNumberModel(1.0, 0.1, 999.0, 0.5));
        spnPeso.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(spnPeso, gbc);

        JLabel lblUrgencia = new JLabel("Urgencia:");
        lblUrgencia.setFont(GardenTheme.FONT_BOLD);
        lblUrgencia.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.0;
        formPanel.add(lblUrgencia, gbc);

        cmbUrgencia = new JComboBox<>(new String[]{"Alta", "Media", "Baja"});
        cmbUrgencia.setSelectedItem("Media");
        cmbUrgencia.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        cmbUrgencia.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(cmbUrgencia, gbc);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.setOpaque(false);
        GardenButton btnCrear = new GardenButton("Crear Pedido");
        btnCrear.setPreferredSize(new Dimension(160, 40));
        btnCrear.addActionListener(e -> crearPedido());
        btnPanel.add(btnCrear);

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        formPanel.add(btnPanel, gbc);

        lblInfo = new JLabel(" ");
        lblInfo.setFont(GardenTheme.FONT_REGULAR);
        lblInfo.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        gbc.gridy = 7;
        formPanel.add(lblInfo, gbc);

        add(formPanel, BorderLayout.CENTER);
    }

    private JTextField crearCampoTexto() {
        JTextField field = new JTextField();
        field.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        field.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        field.setCaretColor(GardenTheme.COLOR_ACENTO);
        field.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_ACENTO));
        return field;
    }

    private void crearPedido() {
        if (cliente == null) {
            ToastNotification.mostrar(this, "Cliente no encontrado", ToastNotification.Tipo.ERROR);
            return;
        }
        String parroquia = (String) cmbParroquia.getSelectedItem();
        if (parroquia == null || parroquia.isEmpty()) {
            ToastNotification.mostrar(this, "Seleccione una parroquia destino", ToastNotification.Tipo.WARNING);
            return;
        }
        String referencia = txtReferencia.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String urgencia = (String) cmbUrgencia.getSelectedItem();

        if (descripcion.isEmpty()) {
            ToastNotification.mostrar(this, "Ingrese una descripcion del paquete", ToastNotification.Tipo.WARNING);
            return;
        }
        double peso;
        try {
            peso = ((Number) spnPeso.getValue()).doubleValue();
        } catch (Exception e) {
            ToastNotification.mostrar(this, "Peso invalido", ToastNotification.Tipo.ERROR);
            return;
        }
        if (peso <= 0) {
            ToastNotification.mostrar(this, "El peso debe ser mayor a 0", ToastNotification.Tipo.WARNING);
            return;
        }
        String destinoCompleto = parroquia;
        if (!referencia.isEmpty()) {
            destinoCompleto += " - " + referencia;
        }
        try {
            String codigoPaquete = "PKG-" + System.currentTimeMillis();
            Paquete paquete = new Paquete(codigoPaquete, descripcion, peso, "Normal");
            paquete.setUrgencia(urgencia != null ? urgencia : "Media");
            model.getMapa().registrar(codigoPaquete, paquete);

            Envio envio = new Envio(cliente, paquete, destinoCompleto);
            envio.setParroquiaDestino(parroquia);
            envio.setReferenciaDestino(referencia);
            envio.validar();

            Dijkstra.ResultadoDijkstra resultado = Dijkstra.calcularDesdeInaquito(
                    model.getGrafoParroquias(), parroquia);
            if (resultado.isEncontrado()) {
                int minutos = resultado.getDistanciaTotalMinutos();
                envio.setTiempoEstimado(minutos);
                envio.setDistancia(minutos * 0.5);
            } else {
                envio.setTiempoEstimado(30);
                envio.setDistancia(15.0);
            }

            model.getCola().encolar(envio);
            model.guardarCSV();

            lblInfo.setText("Pedido " + envio.getCodigoGuia() + " creado! ETA: "
                    + envio.getTiempoEstimado() + " min, "
                    + String.format("%.1f", envio.getDistancia()) + " km");
            lblInfo.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
            txtReferencia.setText("");
            txtDescripcion.setText("");
            spnPeso.setValue(1.0);
            cmbUrgencia.setSelectedItem("Media");
            ToastNotification.mostrar(this, "Pedido " + envio.getCodigoGuia() + " creado!",
                    ToastNotification.Tipo.SUCCESS);
        } catch (IllegalArgumentException e) {
            lblInfo.setText("Error: " + e.getMessage());
            lblInfo.setForeground(GardenTheme.COLOR_ROJO_ERROR);
            ToastNotification.mostrar(this, e.getMessage(), ToastNotification.Tipo.ERROR);
        }
    }
}