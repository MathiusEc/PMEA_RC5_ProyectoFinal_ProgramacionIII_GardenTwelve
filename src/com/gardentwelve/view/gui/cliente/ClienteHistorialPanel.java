package com.gardentwelve.view.gui.cliente;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.util.DateUtils;
import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.BorderLayout;
import java.awt.Color;
import java.util.List;

public class ClienteHistorialPanel extends JPanel {

    private final AppModel model;
    private final Cliente cliente;
    private DefaultTableModel tableModel;

    public ClienteHistorialPanel(AppModel model, Cliente cliente) {
        this.model = model;
        this.cliente = cliente;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Historial de Envios");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new BorderLayout(0, 10));
        contentPanel.setOpaque(false);

        JLabel lblSection = new JLabel("Todos tus envios registrados");
        lblSection.setFont(GardenTheme.FONT_SUBTITLE);
        lblSection.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        contentPanel.add(lblSection, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"Guia", "Destino", "Peso", "Estado", "Fecha"}, 0);
        JTable table = createStyledTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        scrollPane.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

        actualizar();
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

    public void actualizar() {
        tableModel.setRowCount(0);
        List<Envio> enviosCliente = obtenerEnviosCliente();

        for (Envio e : enviosCliente) {
            tableModel.addRow(new Object[]{
                    e.getCodigoGuia(),
                    e.getDestino(),
                    e.getPeso() + " kg",
                    e.getEstado().getDescripcion(),
                    DateUtils.format(e.getFechaCreacion())
            });
        }
    }

    private List<Envio> obtenerEnviosCliente() {
        List<Envio> enviosCliente = new java.util.ArrayList<>();
        List<Envio> todosEnvios = model.getCola().listarTodos();

        for (Envio e : todosEnvios) {
            if (e.getCliente() != null && e.getCliente().getCedula().equals(cliente.getCedula())) {
                enviosCliente.add(e);
            }
        }

        return enviosCliente;
    }
}
