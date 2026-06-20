package com.gardentwelve.view.gui.components;

import com.gardentwelve.view.gui.theme.GardenTheme;
import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class EntityFormDialog extends JDialog {

    public enum TipoCampo { TEXT, COMBO, NUMBER }

    public static class FieldDef {
        public final String label;
        public final TipoCampo tipo;
        public final String[] opciones;
        public final String valorDefecto;

        public FieldDef(String label, TipoCampo tipo) {
            this(label, tipo, null, null);
        }

        public FieldDef(String label, TipoCampo tipo, String[] opciones) {
            this(label, tipo, opciones, null);
        }

        public FieldDef(String label, TipoCampo tipo, String[] opciones, String valorDefecto) {
            this.label = label;
            this.tipo = tipo;
            this.opciones = opciones;
            this.valorDefecto = valorDefecto;
        }
    }

    public static class Resultado {
        public final boolean aceptado;
        public final Map<String, String> valores;

        public Resultado(boolean aceptado, Map<String, String> valores) {
            this.aceptado = aceptado;
            this.valores = valores;
        }
    }

    private final Map<String, JComponent> campos = new LinkedHashMap<>();
    private boolean aceptado = false;

    private EntityFormDialog(Component padre, String titulo, FieldDef[] fields, Map<String, String> preCargar) {
        setTitle(titulo);
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 15, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        for (int i = 0; i < fields.length; i++) {
            FieldDef f = fields[i];

            JLabel label = new JLabel(f.label + ":");
            label.setFont(GardenTheme.FONT_BOLD);
            label.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0.0;
            gbc.anchor = GridBagConstraints.EAST;
            formPanel.add(label, gbc);

            JComponent campo;
            switch (f.tipo) {
                case COMBO:
                    JComboBox<String> combo = new JComboBox<>(f.opciones);
                    combo.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
                    combo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
                    ((JLabel)combo.getRenderer()).setHorizontalAlignment(JLabel.CENTER);
                    if (f.valorDefecto != null) combo.setSelectedItem(f.valorDefecto);
                    if (preCargar != null && preCargar.containsKey(f.label)) {
                        combo.setSelectedItem(preCargar.get(f.label));
                    }
                    campo = combo;
                    break;
                case NUMBER:
                    JSpinner spinner = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 999999.0, 0.5));
                    JSpinner.NumberEditor editor = new JSpinner.NumberEditor(spinner, "#0.0");
                    spinner.setEditor(editor);
                    spinner.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
                    if (preCargar != null && preCargar.containsKey(f.label)) {
                        try {
                            spinner.setValue(Double.parseDouble(preCargar.get(f.label)));
                        } catch (NumberFormatException ignored) {}
                    }
                    campo = spinner;
                    break;
                default:
                    JTextField text = new JTextField(20);
                    text.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
                    text.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
                    text.setCaretColor(GardenTheme.COLOR_VERDE_PRIMARIO);
                    text.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
                    if (f.valorDefecto != null) text.setText(f.valorDefecto);
                    if (preCargar != null && preCargar.containsKey(f.label)) {
                        text.setText(preCargar.get(f.label));
                    }
                    campo = text;
                    break;
            }

            gbc.gridx = 1;
            gbc.weightx = 1.0;
            gbc.anchor = GridBagConstraints.WEST;
            formPanel.add(campo, gbc);

            campos.put(f.label, campo);
        }

        // Botones
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 15, 20));

        GardenButton btnCancelar = new GardenButton("Cancelar");
        btnCancelar.setPreferredSize(new Dimension(120, 35));
        btnCancelar.addActionListener(e -> {
            aceptado = false;
            dispose();
        });

        GardenButton btnGuardar = new GardenButton("Guardar");
        btnGuardar.setPreferredSize(new Dimension(120, 35));
        btnGuardar.addActionListener(e -> {
            Map<String, String> valores = new LinkedHashMap<>();
            boolean valido = true;
            StringBuilder errorMsg = new StringBuilder();

            for (FieldDef f : fields) {
                JComponent c = campos.get(f.label);
                String valor;
                if (c instanceof JTextField) {
                    valor = ((JTextField) c).getText().trim();
                    if (f.tipo != TipoCampo.NUMBER && valor.isEmpty()) {
                        valido = false;
                        errorMsg.append(f.label).append(" no puede estar vacio.\n");
                    }
                } else if (c instanceof JComboBox) {
                    valor = (String) ((JComboBox<?>) c).getSelectedItem();
                    if (valor == null || valor.isEmpty()) {
                        valido = false;
                        errorMsg.append("Seleccione un valor para ").append(f.label).append("\n");
                    }
                } else if (c instanceof JSpinner) {
                    Object val = ((JSpinner) c).getValue();
                    valor = val != null ? val.toString() : "0";
                } else {
                    valor = "";
                }
                valores.put(f.label, valor);
            }

            if (!valido) {
                JOptionPane.showMessageDialog(EntityFormDialog.this,
                        errorMsg.toString(), "Error de validacion",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            aceptado = true;
            dispose();
        });

        btnPanel.add(btnCancelar);
        btnPanel.add(btnGuardar);

        add(formPanel, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(padre);
    }

    public static Resultado mostrar(Component padre, String titulo, FieldDef[] campos) {
        return mostrar(padre, titulo, campos, null);
    }

    public static Resultado mostrar(Component padre, String titulo, FieldDef[] campos,
                                     Map<String, String> preCargar) {
        EntityFormDialog d = new EntityFormDialog(padre, titulo, campos, preCargar);
        d.setVisible(true);

        if (!d.aceptado) return new Resultado(false, null);

        Map<String, String> valores = new LinkedHashMap<>();
        for (FieldDef f : campos) {
            JComponent c = d.campos.get(f.label);
            if (c instanceof JTextField) {
                valores.put(f.label, ((JTextField) c).getText().trim());
            } else if (c instanceof JComboBox) {
                valores.put(f.label, (String) ((JComboBox<?>) c).getSelectedItem());
            } else if (c instanceof JSpinner) {
                valores.put(f.label, ((JSpinner) c).getValue().toString());
            }
        }
        return new Resultado(true, valores);
    }
}
