package com.gardentwelve.view.gui.components;

import com.gardentwelve.view.gui.theme.GardenTheme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class EntityTable extends JPanel {

    private final DefaultTableModel modeloTabla;
    private final JTable tabla;
    private final TableRowSorter<DefaultTableModel> sorter;
    private final JTextField txtBuscar;
    private final JPanel panelBotones;

    private Runnable onAgregar;
    private Runnable onEditar;
    private Runnable onEliminar;
    private Runnable onRefrescar;

    public EntityTable(String[] columnas) {
        this(columnas, true);
    }

    public EntityTable(String[] columnas, boolean mostrarBuscador) {
        setLayout(new BorderLayout(0, 10));
        setOpaque(false);

        // Buscador
        JPanel panelBusqueda = new JPanel(new BorderLayout(10, 0));
        panelBusqueda.setOpaque(false);
        panelBusqueda.setBorder(new EmptyBorder(0, 0, 5, 0));

        txtBuscar = new JTextField();
        txtBuscar.setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        txtBuscar.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        txtBuscar.setCaretColor(GardenTheme.COLOR_VERDE_PRIMARIO);
        txtBuscar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA),
                new EmptyBorder(5, 10, 5, 10)));

        JLabel lblBuscar = new JLabel("\uD83D\uDD0D");
        lblBuscar.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblBuscar.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        lblBuscar.setBorder(new EmptyBorder(0, 5, 0, 0));

        JPanel inputBuscar = new JPanel(new BorderLayout());
        inputBuscar.setOpaque(false);
        inputBuscar.add(lblBuscar, BorderLayout.WEST);
        inputBuscar.add(txtBuscar, BorderLayout.CENTER);

        GardenButton btnRefrescar = new GardenButton("Refrescar");
        btnRefrescar.setPreferredSize(new Dimension(100, 30));
        btnRefrescar.addActionListener(e -> {
            if (onRefrescar != null) onRefrescar.run();
        });

        panelBusqueda.add(inputBuscar, BorderLayout.CENTER);
        panelBusqueda.add(btnRefrescar, BorderLayout.EAST);
        panelBusqueda.setVisible(mostrarBuscador);

        // Tabla
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        sorter = new TableRowSorter<>(modeloTabla);
        tabla.setRowSorter(sorter);

        tabla.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        tabla.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        tabla.setGridColor(GardenTheme.COLOR_RUTA_INACTIVA);
        tabla.setRowHeight(30);
        tabla.setFont(GardenTheme.FONT_REGULAR);
        tabla.setSelectionBackground(GardenTheme.COLOR_VERDE_OSCURO);
        tabla.setSelectionForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        tabla.getTableHeader().setReorderingAllowed(false);

        JTableHeader header = tabla.getTableHeader();
        header.setBackground(GardenTheme.COLOR_VERDE_OSCURO);
        header.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        header.setFont(GardenTheme.FONT_BOLD);
        header.setReorderingAllowed(false);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        scroll.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));

        // Botones
        panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelBotones.setOpaque(false);

        // Filtro
        txtBuscar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            private void filtrar() {
                String texto = txtBuscar.getText().trim();
                if (texto.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto));
                }
            }
        });

        add(panelBusqueda, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    public void setOnAgregar(Runnable r) { this.onAgregar = r; }
    public void setOnEditar(Runnable r) { this.onEditar = r; }
    public void setOnEliminar(Runnable r) { this.onEliminar = r; }
    public void setOnRefrescar(Runnable r) { this.onRefrescar = r; }

    public GardenButton agregarBoton(String texto, Runnable callback) {
        GardenButton btn = new GardenButton(texto);
        btn.setPreferredSize(new Dimension(130, 32));
        btn.addActionListener(e -> callback.run());
        panelBotones.add(btn);
        return btn;
    }

    public void agregarFila(Object[] fila) {
        modeloTabla.addRow(fila);
    }

    public void eliminarFila(int fila) {
        if (fila >= 0 && fila < modeloTabla.getRowCount()) {
            modeloTabla.removeRow(fila);
        }
    }

    public void actualizarFila(int fila, Object[] datos) {
        if (fila >= 0 && fila < modeloTabla.getRowCount()) {
            for (int i = 0; i < datos.length && i < modeloTabla.getColumnCount(); i++) {
                modeloTabla.setValueAt(datos[i], fila, i);
            }
        }
    }

    public void limpiar() {
        modeloTabla.setRowCount(0);
    }

    public int getFilaSeleccionada() {
        int viewRow = tabla.getSelectedRow();
        if (viewRow < 0) return -1;
        return tabla.convertRowIndexToModel(viewRow);
    }

    public Object getValor(int fila, int col) {
        if (fila >= 0 && fila < modeloTabla.getRowCount()
                && col >= 0 && col < modeloTabla.getColumnCount()) {
            return modeloTabla.getValueAt(fila, col);
        }
        return null;
    }

    public int getCantidadFilas() {
        return modeloTabla.getRowCount();
    }

    public String getTextoBusqueda() {
        return txtBuscar.getText().trim();
    }

    public JTable getTabla() {
        return tabla;
    }
}
