package com.gardentwelve.view.gui.admin;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.controller.AntApiService;
import com.gardentwelve.model.EstadoRepartidor;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.model.util.Validator;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class VerificacionLegalPanel extends JPanel {

    private final AppModel model;
    private DefaultTableModel tableModel;
    private JLabel lblResultado;

    public VerificacionLegalPanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Verificacion de Estado Legal del Repartidor");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new BorderLayout(0, 15));
        contentPanel.setOpaque(false);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        searchPanel.setOpaque(true);
        searchPanel.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA, 1, true),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblCedula = new JLabel("Cedula:");
        lblCedula.setFont(GardenTheme.FONT_BOLD);
        lblCedula.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        JTextField txtCedula = new JTextField(15);
        txtCedula.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        txtCedula.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        txtCedula.setCaretColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        txtCedula.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));

        JButton btnVerificar = new JButton("Verificar");
        btnVerificar.setBackground(GardenTheme.COLOR_VERDE_PRIMARIO);
        btnVerificar.setForeground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        btnVerificar.setFont(GardenTheme.FONT_BOLD);
        btnVerificar.setFocusPainted(false);
        btnVerificar.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        lblResultado = new JLabel("Esperando consulta...");
        lblResultado.setFont(GardenTheme.FONT_BOLD);
        lblResultado.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        btnVerificar.addActionListener(e -> verificarCedula(txtCedula.getText().trim()));

        searchPanel.add(lblCedula);
        searchPanel.add(txtCedula);
        searchPanel.add(btnVerificar);
        searchPanel.add(lblResultado);

        contentPanel.add(searchPanel, BorderLayout.NORTH);

        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setOpaque(false);

        JLabel lblSection = new JLabel("Listado de Repartidores Registrados");
        lblSection.setFont(GardenTheme.FONT_SUBTITLE);
        lblSection.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        tablePanel.add(lblSection, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"Cedula", "Nombre", "Licencia", "Estado Legal"}, 0);
        JTable table = createStyledTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        scrollPane.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        contentPanel.add(tablePanel, BorderLayout.CENTER);
        add(contentPanel, BorderLayout.CENTER);

        actualizarTabla();
    }

    private void verificarCedula(String cedula) {
        if (cedula.isEmpty()) {
            lblResultado.setText("Por favor ingrese una cedula.");
            lblResultado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
            return;
        }

        try {
            Validator.validarCedula(cedula);
            Repartidor r = model.getListaRepartidores().buscarPorCedula(cedula);
            if (r != null) {
                AntApiService.AntData data = AntApiService.verificarConductor(cedula);
                if (data != null) {
                    if (data.tieneAntecedentes) {
                        lblResultado.setText("Estado Legal: RECHAZADO (Antecedentes) / Licencia: " + data.tipoLicencia);
                        lblResultado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
                    } else if (data.vigenciaLicencia.isBefore(java.time.LocalDate.now())) {
                        lblResultado.setText("Estado Legal: CADUCADO / Licencia: " + data.tipoLicencia);
                        lblResultado.setForeground(GardenTheme.COLOR_ALERTA);
                    } else {
                        lblResultado.setText("Estado Legal: VIGENTE / SIN NOVEDAD / Licencia: " + data.tipoLicencia);
                        lblResultado.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
                    }
                } else {
                    lblResultado.setText("Sin registros en ANT, usando estado interno: " + r.getEstado().getDescripcion());
                    lblResultado.setForeground(GardenTheme.COLOR_ALERTA);
                }
            } else {
                lblResultado.setText("Error: Repartidor no encontrado.");
                lblResultado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
            }
        } catch (IllegalArgumentException ex) {
            lblResultado.setText(ex.getMessage());
            lblResultado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
        }
    }

    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        table.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        table.setGridColor(GardenTheme.COLOR_RUTA_INACTIVA);
        table.setRowHeight(30);
        table.setFont(GardenTheme.FONT_REGULAR);

        JTableHeader header = table.getTableHeader();
        header.setBackground(GardenTheme.COLOR_VERDE_OSCURO);
        header.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        header.setFont(GardenTheme.FONT_BOLD);
        header.setReorderingAllowed(false);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        return table;
    }

    public void actualizarTabla() {
        tableModel.setRowCount(0);
        for (Repartidor r : model.getListaRepartidores().listarRepartidores()) {
            String estadoLegal = "N/A";
            AntApiService.AntData data = AntApiService.verificarConductor(r.getCedula());
            if (data != null) {
                if (data.tieneAntecedentes) estadoLegal = "ANTECEDENTES";
                else if (data.vigenciaLicencia.isBefore(java.time.LocalDate.now())) estadoLegal = "LICENCIA CADUCADA";
                else estadoLegal = "VIGENTE";
            } else {
                estadoLegal = r.getEstado() == EstadoRepartidor.ACTIVO
                        ? "VIGENTE (INTERNO)" : r.getEstado().getDescripcion();
            }
            tableModel.addRow(new Object[]{
                    r.getCedula(),
                    r.getNombre() + " " + r.getApellido(),
                    data != null ? data.tipoLicencia : r.getLicencia(),
                    estadoLegal
            });
        }
    }
}
