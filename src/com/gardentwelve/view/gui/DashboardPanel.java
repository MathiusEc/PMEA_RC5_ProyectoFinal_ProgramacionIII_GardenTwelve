package com.gardentwelve.view.gui;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class DashboardPanel extends JPanel {

    private final AppModel model;
    private DefaultTableModel enviosTableModel;
    private DefaultTableModel repartidoresTableModel;

    public DashboardPanel(AppModel model) {
        this.model = model;

        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel lblTitle = new JLabel("Panel General (Dashboard)");
        lblTitle.setFont(GardenTheme.FONT_TITLE);
        lblTitle.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(lblTitle, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        contentPanel.setOpaque(false);

        JPanel flotaPanel = createSeccionPanel("Estado de Flota Vehicular");
        repartidoresTableModel = new DefaultTableModel(new String[]{"Cedula", "Nombre", "Estado", "Vehiculo"}, 0);
        JTable tableRepartidores = createStyledTable(repartidoresTableModel);
        JScrollPane scrollRepartidores = new JScrollPane(tableRepartidores);
        scrollRepartidores.getViewport().setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        scrollRepartidores.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        flotaPanel.add(scrollRepartidores, BorderLayout.CENTER);
        contentPanel.add(flotaPanel);

        JPanel colaPanel = createSeccionPanel("Cola de Despachos (FIFO)");
        enviosTableModel = new DefaultTableModel(new String[]{"Guia", "Destino", "Peso"}, 0);
        JTable tableEnvios = createStyledTable(enviosTableModel);
        JScrollPane scrollEnvios = new JScrollPane(tableEnvios);
        scrollEnvios.getViewport().setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        scrollEnvios.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        colaPanel.add(scrollEnvios, BorderLayout.CENTER);
        contentPanel.add(colaPanel);

        add(contentPanel, BorderLayout.CENTER);

        actualizarTablas();
    }

    private JPanel createSeccionPanel(String title) {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setOpaque(false);
        JLabel lblSection = new JLabel(title);
        lblSection.setFont(GardenTheme.FONT_SUBTITLE);
        lblSection.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        panel.add(lblSection, BorderLayout.NORTH);
        return panel;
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

    public void actualizarTablas() {
        repartidoresTableModel.setRowCount(0);
        for (Repartidor actual : model.getListaRepartidores().listarRepartidores()) {
            String vehiculo = actual.getVehiculoAsignado() != null ? actual.getVehiculoAsignado().getPlaca() : "N/A";
            repartidoresTableModel.addRow(new Object[]{
                    actual.getCedula(),
                    actual.getNombre() + " " + actual.getApellido(),
                    actual.getEstado().toString(),
                    vehiculo
            });
        }

        enviosTableModel.setRowCount(0);
        List<Envio> envios = model.getCola().listarTodos();
        for (Envio e : envios) {
            enviosTableModel.addRow(new Object[]{
                    e.getCodigoGuia(),
                    e.getDestino(),
                    e.getPeso() + " kg"
            });
        }
    }
}
