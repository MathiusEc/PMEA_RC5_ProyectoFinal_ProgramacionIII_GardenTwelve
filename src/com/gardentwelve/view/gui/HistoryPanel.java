package com.gardentwelve.view.gui;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.IntentoFallido;
import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.Collections;
import java.util.List;

public class HistoryPanel extends JPanel {

    private final AppModel model;
    private DefaultTableModel fallidosTableModel;

    public HistoryPanel(AppModel model) {
        this.model = model;

        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel lblTitle = new JLabel("Historial de Incidencias");
        lblTitle.setFont(GardenTheme.FONT_TITLE);
        lblTitle.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(lblTitle, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new BorderLayout(0, 10));
        contentPanel.setOpaque(false);

        JLabel lblSection = new JLabel("Registro de Entregas Fallidas (LIFO)");
        lblSection.setFont(GardenTheme.FONT_SUBTITLE);
        lblSection.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        contentPanel.add(lblSection, BorderLayout.NORTH);

        fallidosTableModel = new DefaultTableModel(new String[]{"Guia", "Motivo", "Fecha", "Notas"}, 0);
        JTable tableFallidos = createStyledTable(fallidosTableModel);
        JScrollPane scrollFallidos = new JScrollPane(tableFallidos);
        scrollFallidos.getViewport().setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        scrollFallidos.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));

        contentPanel.add(scrollFallidos, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        actualizarTablas();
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
        fallidosTableModel.setRowCount(0);

        List<IntentoFallido> todos = model.getPila().obtenerTodos();
        Collections.reverse(todos);
        for (IntentoFallido f : todos) {
            fallidosTableModel.addRow(new Object[]{
                    f.getCodigoGuia(),
                    f.getMotivo(),
                    DateUtils.format(f.getFecha()),
                    f.getNotas()
            });
        }
    }
}
