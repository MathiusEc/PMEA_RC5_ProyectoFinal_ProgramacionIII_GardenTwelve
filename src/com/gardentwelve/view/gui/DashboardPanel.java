package com.gardentwelve.view.gui;

import com.gardentwelve.model.Envio;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.model.estructuras.Cola;
import com.gardentwelve.model.estructuras.ListaRepartidores;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardPanel extends JPanel {

    private Cola colaEnvios;
    private ListaRepartidores listaRepartidores;
    
    private DefaultTableModel enviosTableModel;
    private DefaultTableModel repartidoresTableModel;

    public DashboardPanel(Cola colaEnvios, ListaRepartidores listaRepartidores) {
        this.colaEnvios = colaEnvios;
        this.listaRepartidores = listaRepartidores;

        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        // Título Principal
        JLabel lblTitle = new JLabel("Panel General (Dashboard)");
        lblTitle.setFont(GardenTheme.FONT_TITLE);
        lblTitle.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(lblTitle, BorderLayout.NORTH);

        // Contenedor principal de 2 columnas
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        contentPanel.setOpaque(false);

        // Columna 1: Flota Vehicular
        JPanel flotaPanel = createSeccionPanel("Estado de Flota Vehicular");
        repartidoresTableModel = new DefaultTableModel(new String[]{"Cédula", "Nombre", "Estado"}, 0);
        JTable tableRepartidores = createStyledTable(repartidoresTableModel);
        JScrollPane scrollRepartidores = new JScrollPane(tableRepartidores);
        scrollRepartidores.getViewport().setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        scrollRepartidores.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        flotaPanel.add(scrollRepartidores, BorderLayout.CENTER);
        contentPanel.add(flotaPanel);

        // Columna 2: Cola de Despachos (FIFO)
        JPanel colaPanel = createSeccionPanel("Cola de Despachos (FIFO)");
        enviosTableModel = new DefaultTableModel(new String[]{"Guía", "Destino", "Peso"}, 0);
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
        for(int i = 0; i < table.getColumnCount(); i++){
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        return table;
    }

    public void actualizarTablas() {
        // Llenar tabla de repartidores
        repartidoresTableModel.setRowCount(0);
        for (Repartidor actual : listaRepartidores.listarRepartidores()) {
            repartidoresTableModel.addRow(new Object[]{
                    actual.getCedula(),
                    actual.getNombre() + " " + actual.getApellido(),
                    actual.getEstado().toString()
            });
        }

        // Llenar tabla de envíos (Cola)
        enviosTableModel.setRowCount(0);
        // Para mostrar la cola sin desencolar, necesitamos extraer todos y volver a encolar o usar un iterador si existiera.
        // Simularemos la vista obteniendo la lista temporal (para Mock).
        // En un escenario real, si la Cola no expone método iterar, desencolamos y reencolamos, 
        // pero por simplicidad usaremos un truco seguro (extraer a una lista y volver a insertar).
        List<Envio> temp = new ArrayList<>();
        while (!colaEnvios.estaVacia()) {
            temp.add(colaEnvios.desencolar());
        }
        for (Envio e : temp) {
            enviosTableModel.addRow(new Object[]{
                    e.getCodigoGuia(),
                    e.getDestino(),
                    e.getPeso() + " kg"
            });
            colaEnvios.encolar(e);
        }
    }
}
