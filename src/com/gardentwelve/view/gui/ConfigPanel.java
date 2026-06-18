package com.gardentwelve.view.gui;

import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.gardentwelve.model.estructuras.ListaRepartidores;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.model.util.Validator;

public class ConfigPanel extends JPanel {

    private ListaRepartidores listaRepartidores;

    public ConfigPanel(ListaRepartidores listaRepartidores) {
        this.listaRepartidores = listaRepartidores;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        // Título Principal
        JLabel lblTitle = new JLabel("Configuración del Sistema");
        lblTitle.setFont(GardenTheme.FONT_TITLE);
        lblTitle.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(lblTitle, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);

        // Verificación Legal de Repartidor (US-4)
        JPanel panelLegal = createSection("Verificación de Estado Legal del Repartidor");
        JPanel formLegal = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        formLegal.setOpaque(false);
        
        JLabel lblCedula = new JLabel("Cédula:");
        lblCedula.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        lblCedula.setFont(GardenTheme.FONT_REGULAR);
        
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
        
        JLabel lblResultado = new JLabel("Esperando consulta...");
        lblResultado.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        lblResultado.setFont(GardenTheme.FONT_REGULAR);

        btnVerificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cedula = txtCedula.getText();
                if (cedula.isEmpty()) {
                    lblResultado.setText("Por favor ingrese una cédula.");
                    lblResultado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
                    return;
                }

                try {
                    Validator.validarCedula(cedula);
                    Repartidor r = listaRepartidores.buscarPorCedula(cedula);
                    if (r != null) {
                        if (r.getEstado() == com.gardentwelve.model.EstadoRepartidor.ACTIVO) {
                            lblResultado.setText("Estado Legal: VIGENTE / SIN NOVEDAD");
                            lblResultado.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
                        } else {
                            lblResultado.setText("Estado Legal: " + r.getEstado() + " / REQUIERE ATENCIÓN");
                            lblResultado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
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
        });

        formLegal.add(lblCedula);
        formLegal.add(txtCedula);
        formLegal.add(btnVerificar);
        formLegal.add(lblResultado);
        panelLegal.add(formLegal, BorderLayout.CENTER);

        // Agregar secciones al contenedor principal
        contentPanel.add(panelLegal);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Simulación: Gestión de Entidades
        JPanel panelGestion = createSection("Gestión de Entidades Rápidas");
        JPanel btnsGestion = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        btnsGestion.setOpaque(false);

        btnsGestion.add(createActionButton("Registrar Cliente"));
        btnsGestion.add(createActionButton("Registrar Repartidor"));
        btnsGestion.add(createActionButton("Generar Envío Manual"));

        panelGestion.add(btnsGestion, BorderLayout.CENTER);
        contentPanel.add(panelGestion);

        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createSection(String title) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(true);
        panel.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA, 1, true),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(GardenTheme.FONT_SUBTITLE);
        lblTitle.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        panel.add(lblTitle, BorderLayout.NORTH);
        
        return panel;
    }

    private JButton createActionButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        btn.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        btn.setFont(GardenTheme.FONT_REGULAR);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GardenTheme.COLOR_VERDE_PRIMARIO),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return btn;
    }
}
