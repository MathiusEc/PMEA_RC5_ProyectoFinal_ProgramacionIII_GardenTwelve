package com.gardentwelve.view.gui.admin;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.EstadoRepartidor;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.view.gui.components.EntityFormDialog;
import com.gardentwelve.view.gui.components.ToastNotification;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.LinkedHashMap;

public class FlotaPanel extends JPanel {

    private final AppModel model;
    private DefaultTableModel tableModel;

    public FlotaPanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Control de Estado de Flota Vehicular");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new BorderLayout(0, 10));
        contentPanel.setOpaque(false);

        JLabel lblSection = new JLabel("Vehiculos Asignados a Repartidores");
        lblSection.setFont(GardenTheme.FONT_SUBTITLE);
        lblSection.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        contentPanel.add(lblSection, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"Cedula", "Repartidor", "Licencia", "Estado", "Ultima Actualizacion"}, 0);
        JTable table = createStyledTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        scrollPane.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnPanel.setOpaque(false);

        JButton btnCambiarEstado = new JButton("Cambiar Estado");
        btnCambiarEstado.setBackground(GardenTheme.COLOR_VERDE_PRIMARIO);
        btnCambiarEstado.setForeground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        btnCambiarEstado.setFont(GardenTheme.FONT_BOLD);
        btnCambiarEstado.setFocusPainted(false);
        btnCambiarEstado.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btnCambiarEstado.addActionListener(e -> cambiarEstado(table.getSelectedRow()));

        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        btnRefrescar.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        btnRefrescar.setFont(GardenTheme.FONT_BOLD);
        btnRefrescar.setFocusPainted(false);
        btnRefrescar.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        btnRefrescar.addActionListener(e -> actualizarTabla());

        btnPanel.add(btnCambiarEstado);
        btnPanel.add(btnRefrescar);
        contentPanel.add(btnPanel, BorderLayout.SOUTH);

        add(contentPanel, BorderLayout.CENTER);
        actualizarTabla();
    }

    private void cambiarEstado(int fila) {
        if (fila < 0) {
            ToastNotification.mostrar(this, "Seleccione un repartidor", ToastNotification.Tipo.WARNING);
            return;
        }

        String cedula = (String) tableModel.getValueAt(fila, 0);
        Repartidor repartidor = model.getListaRepartidores().buscarPorCedula(cedula);
        if (repartidor == null) return;

        EntityFormDialog.FieldDef[] campos = {
                new EntityFormDialog.FieldDef("Estado", EntityFormDialog.TipoCampo.COMBO,
                        new String[]{"ACTIVO", "SUSPENDIDO", "INACTIVO"})
        };

        java.util.Map<String, String> preCargar = new LinkedHashMap<>();
        preCargar.put("Estado", repartidor.getEstado().toString());

        EntityFormDialog.Resultado r = EntityFormDialog.mostrar(this, "Cambiar Estado de Flota", campos, preCargar);
        if (r != null && r.aceptado) {
            try {
                EstadoRepartidor nuevoEstado = EstadoRepartidor.valueOf(r.valores.get("Estado"));
                repartidor.setEstado(nuevoEstado);
                actualizarTabla();
                model.guardarCSV();
                ToastNotification.mostrar(this, "Estado actualizado a " + nuevoEstado.getDescripcion(),
                        ToastNotification.Tipo.SUCCESS);
            } catch (IllegalArgumentException e) {
                ToastNotification.mostrar(this, "Estado no valido", ToastNotification.Tipo.ERROR);
            }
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
            tableModel.addRow(new Object[]{
                    r.getCedula(),
                    r.getNombre() + " " + r.getApellido(),
                    r.getLicencia(),
                    r.getEstado().getDescripcion(),
                    com.gardentwelve.model.util.DateUtils.format(r.getUltimaActualizacion())
            });
        }
    }
}
