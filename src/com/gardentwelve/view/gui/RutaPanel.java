package com.gardentwelve.view.gui;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.controller.Dijkstra;
import com.gardentwelve.model.estructuras.GrafoParroquias;
import com.gardentwelve.model.estructuras.NodoParroquia;
import com.gardentwelve.view.gui.components.GardenButton;
import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;

public class RutaPanel extends JPanel {

    private final AppModel model;
    private MapPanel mapPanel;
    private JComboBox<String> cbxParroquiaDestino;
    private JTextField txtReferencia;
    private JLabel lblDistancia;
    private JLabel lblTiempoEstimado;
    private JLabel lblRuta;
    private GardenButton btnCalcularRuta;
    private GardenButton btnLimpiarRuta;

    private List<NodoParroquia> rutaActual;
    private int distanciaActualMinutos;

    public RutaPanel(AppModel model) {
        this.model = model;
        setLayout(new BorderLayout());
        setOpaque(false);

        initComponents();
        setupLayout();
        cargarParroquias();
    }

    private void initComponents() {
        mapPanel = new MapPanel();
        mapPanel.setGrafo(model.getGrafoParroquias());

        cbxParroquiaDestino = new JComboBox<>();
        cbxParroquiaDestino.setPreferredSize(new Dimension(250, 35));
        cbxParroquiaDestino.setFont(GardenTheme.FONT_REGULAR);
        cbxParroquiaDestino.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        cbxParroquiaDestino.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        cbxParroquiaDestino.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        cbxParroquiaDestino.setEditable(true);

        txtReferencia = new JTextField();
        txtReferencia.setPreferredSize(new Dimension(250, 35));
        txtReferencia.setFont(GardenTheme.FONT_REGULAR);
        txtReferencia.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        txtReferencia.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        txtReferencia.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        btnCalcularRuta = new GardenButton("Calcular Ruta");
        btnCalcularRuta.setPreferredSize(new Dimension(180, 40));
        btnCalcularRuta.addActionListener(e -> calcularYMostrarRuta());

        btnLimpiarRuta = new GardenButton("Limpiar");
        btnLimpiarRuta.setPreferredSize(new Dimension(100, 40));
        btnLimpiarRuta.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        btnLimpiarRuta.setBorderPainted(true);
        btnLimpiarRuta.setBorder(BorderFactory.createLineBorder(GardenTheme.COLOR_RUTA_INACTIVA));
        btnLimpiarRuta.addActionListener(e -> limpiarRuta());

        lblDistancia = new JLabel("Distancia: --");
        lblDistancia.setFont(GardenTheme.FONT_BOLD);
        lblDistancia.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);

        lblTiempoEstimado = new JLabel("Tiempo estimado: --");
        lblTiempoEstimado.setFont(GardenTheme.FONT_REGULAR);
        lblTiempoEstimado.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        lblRuta = new JLabel("Ruta: Seleccione una parroquia");
        lblRuta.setFont(GardenTheme.FONT_REGULAR);
        lblRuta.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
    }

    private void setupLayout() {
        // Panel izquierdo - Controles
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setOpaque(false);
        leftPanel.setPreferredSize(new Dimension(350, 0));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel title = new JLabel("CALCULADOR DE RUTAS DMQ");
        title.setFont(GardenTheme.FONT_TITLE);
        title.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        title.setAlignmentX(CENTER_ALIGNMENT);
        leftPanel.add(title);
        leftPanel.add(Box.createVerticalStrut(20));

        // Card de selección
        GardenCard cardSeleccion = new GardenCard(15);
        cardSeleccion.setLayout(new BoxLayout(cardSeleccion, BoxLayout.Y_AXIS));
        cardSeleccion.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        cardSeleccion.setAlignmentX(CENTER_ALIGNMENT);
        cardSeleccion.setMaximumSize(new Dimension(310, 300));

        JLabel lblOrigen = new JLabel("Origen: Iñaquito (Almacén Central)");
        lblOrigen.setFont(GardenTheme.FONT_BOLD);
        lblOrigen.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        lblOrigen.setAlignmentX(CENTER_ALIGNMENT);

        JLabel lblDestino = new JLabel("Destino (Parroquia):");
        lblDestino.setFont(GardenTheme.FONT_REGULAR);
        lblDestino.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        lblDestino.setAlignmentX(CENTER_ALIGNMENT);

        JLabel lblRef = new JLabel("Punto de referencia (opcional):");
        lblRef.setFont(GardenTheme.FONT_REGULAR);
        lblRef.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        lblRef.setAlignmentX(CENTER_ALIGNMENT);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.setOpaque(false);
        btnPanel.add(btnCalcularRuta);
        btnPanel.add(btnLimpiarRuta);

        cardSeleccion.add(lblOrigen);
        cardSeleccion.add(Box.createVerticalStrut(15));
        cardSeleccion.add(lblDestino);
        cardSeleccion.add(Box.createVerticalStrut(5));
        cardSeleccion.add(cbxParroquiaDestino);
        cardSeleccion.add(Box.createVerticalStrut(15));
        cardSeleccion.add(lblRef);
        cardSeleccion.add(Box.createVerticalStrut(5));
        cardSeleccion.add(txtReferencia);
        cardSeleccion.add(Box.createVerticalStrut(20));
        cardSeleccion.add(btnPanel);

        leftPanel.add(cardSeleccion);
        leftPanel.add(Box.createVerticalStrut(20));

        // Card de resultados
        GardenCard cardResultados = new GardenCard(15);
        cardResultados.setLayout(new BoxLayout(cardResultados, BoxLayout.Y_AXIS));
        cardResultados.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        cardResultados.setAlignmentX(CENTER_ALIGNMENT);
        cardResultados.setMaximumSize(new Dimension(310, 200));

        JLabel lblResultadosTitle = new JLabel("RESULTADO");
        lblResultadosTitle.setFont(GardenTheme.FONT_BOLD);
        lblResultadosTitle.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        lblResultadosTitle.setAlignmentX(CENTER_ALIGNMENT);

        cardResultados.add(lblResultadosTitle);
        cardResultados.add(Box.createVerticalStrut(15));
        cardResultados.add(lblDistancia);
        cardResultados.add(Box.createVerticalStrut(10));
        cardResultados.add(lblTiempoEstimado);
        cardResultados.add(Box.createVerticalStrut(10));
        cardResultados.add(lblRuta);

        leftPanel.add(cardResultados);
        leftPanel.add(Box.createVerticalGlue());

        add(leftPanel, BorderLayout.WEST);

        // Panel derecho - Mapa
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setOpaque(false);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 20));
        rightPanel.add(mapPanel, BorderLayout.CENTER);

        add(rightPanel, BorderLayout.CENTER);
    }

    private void cargarParroquias() {
        GrafoParroquias grafo = model.getGrafoParroquias();
        List<NodoParroquia> nodos = grafo.getTodosNodos();
        nodos.sort((a, b) -> a.getNombre().compareTo(b.getNombre()));

        cbxParroquiaDestino.removeAllItems();
        cbxParroquiaDestino.addItem("Seleccione una parroquia...");
        for (NodoParroquia nodo : nodos) {
            if (!nodo.getNombre().equals("Iñaquito")) {
                cbxParroquiaDestino.addItem(nodo.getNombre());
            }
        }
    }

    private void calcularYMostrarRuta() {
        String parroquiaSeleccionada = (String) cbxParroquiaDestino.getSelectedItem();
        String referencia = txtReferencia.getText().trim();

        if (parroquiaSeleccionada == null || parroquiaSeleccionada.equals("Seleccione una parroquia...")) {
            return;
        }

        GrafoParroquias grafo = model.getGrafoParroquias();
        Dijkstra.ResultadoDijkstra resultado = Dijkstra.calcularDesdeInaquito(grafo, parroquiaSeleccionada);

        if (resultado.isEncontrado()) {
            rutaActual = resultado.getCamino();
            distanciaActualMinutos = resultado.getDistanciaTotalMinutos();

            mapPanel.setRutaDijkstra(rutaActual, parroquiaSeleccionada);

            lblDistancia.setText("Distancia: " + distanciaActualMinutos + " min");
            lblTiempoEstimado.setText("Tiempo estimado: ~" + distanciaActualMinutos + " min");

            StringBuilder rutaStr = new StringBuilder("Ruta: ");
            for (int i = 0; i < rutaActual.size(); i++) {
                rutaStr.append(rutaActual.get(i).getNombre());
                if (i < rutaActual.size() - 1) rutaStr.append(" → ");
            }
            lblRuta.setText(rutaStr.toString());

            if (!referencia.isEmpty()) {
                lblRuta.setText(lblRuta.getText() + " [" + referencia + "]");
            }
        } else {
            lblDistancia.setText("Distancia: No hay ruta");
            lblTiempoEstimado.setText("Tiempo estimado: --");
            lblRuta.setText("Ruta: No se encontró camino");
        }
    }

    private void limpiarRuta() {
        cbxParroquiaDestino.setSelectedIndex(0);
        txtReferencia.setText("");
        rutaActual = null;
        distanciaActualMinutos = 0;
        mapPanel.limpiarRuta();
        lblDistancia.setText("Distancia: --");
        lblTiempoEstimado.setText("Tiempo estimado: --");
        lblRuta.setText("Ruta: Seleccione una parroquia");
    }

    public MapPanel getMapPanel() {
        return mapPanel;
    }

    public List<NodoParroquia> getRutaActual() {
        return rutaActual;
    }

    public int getDistanciaActualMinutos() {
        return distanciaActualMinutos;
    }

    public String getParroquiaSeleccionada() {
        return (String) cbxParroquiaDestino.getSelectedItem();
    }

    public String getReferencia() {
        return txtReferencia.getText().trim();
    }
}