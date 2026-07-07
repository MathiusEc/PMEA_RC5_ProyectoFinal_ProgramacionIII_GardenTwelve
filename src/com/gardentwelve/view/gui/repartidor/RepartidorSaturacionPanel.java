package com.gardentwelve.view.gui.repartidor;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
import com.gardentwelve.model.Repartidor;
import com.gardentwelve.view.gui.components.GardenCard;
import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;

public class RepartidorSaturacionPanel extends JPanel {

    private final AppModel model;
    private final Repartidor repartidor;
    private JLabel lblEstado;
    private JLabel lblHoras;
    private JLabel lblEntregas;

    public RepartidorSaturacionPanel(AppModel model, Repartidor repartidor) {
        this.model = model;
        this.repartidor = repartidor;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Prevencion de Saturacion Horaria");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);

        GardenCard estadoCard = new GardenCard(15);
        estadoCard.setLayout(new BoxLayout(estadoCard, BoxLayout.Y_AXIS));
        estadoCard.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        estadoCard.setMaximumSize(new Dimension(600, 180));

        JLabel estadoTitle = new JLabel("ESTADO ACTUAL");
        estadoTitle.setFont(GardenTheme.FONT_BOLD);
        estadoTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        lblEstado = new JLabel("Calculando...");
        lblEstado.setFont(GardenTheme.FONT_TITLE);
        lblEstado.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);

        estadoCard.add(estadoTitle);
        estadoCard.add(Box.createVerticalStrut(10));
        estadoCard.add(lblEstado);

        GardenCard horasCard = new GardenCard(15);
        horasCard.setLayout(new BoxLayout(horasCard, BoxLayout.Y_AXIS));
        horasCard.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        horasCard.setMaximumSize(new Dimension(600, 180));

        JLabel horasTitle = new JLabel("HORAS ESTIMADAS DE RUTA");
        horasTitle.setFont(GardenTheme.FONT_BOLD);
        horasTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        lblHoras = new JLabel("0.0 h");
        lblHoras.setFont(GardenTheme.FONT_LARGE_NUMBER);
        lblHoras.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        horasCard.add(horasTitle);
        horasCard.add(Box.createVerticalStrut(10));
        horasCard.add(lblHoras);

        GardenCard entregasCard = new GardenCard(15);
        entregasCard.setLayout(new BoxLayout(entregasCard, BoxLayout.Y_AXIS));
        entregasCard.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        entregasCard.setMaximumSize(new Dimension(600, 180));

        JLabel entregasTitle = new JLabel("ENTREGAS ASIGNADAS");
        entregasTitle.setFont(GardenTheme.FONT_BOLD);
        entregasTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        lblEntregas = new JLabel("0");
        lblEntregas.setFont(GardenTheme.FONT_LARGE_NUMBER);
        lblEntregas.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        entregasCard.add(entregasTitle);
        entregasCard.add(Box.createVerticalStrut(10));
        entregasCard.add(lblEntregas);

        contentPanel.add(estadoCard);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(horasCard);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(entregasCard);

        add(contentPanel, BorderLayout.CENTER);

        actualizar();
    }

    public void actualizar() {
        if (repartidor == null) return;

        List<Envio> enviosAsignados = obtenerEnviosAsignados();
        int cantidadEntregas = enviosAsignados.size();

        double horasRuta = 1.0; // 1 hora base
        int minutosTotales = 0;
        
        for (Envio e : enviosAsignados) {
            if (e.getParroquiaDestino() != null && !e.getParroquiaDestino().isEmpty()) {
                com.gardentwelve.controller.Dijkstra.ResultadoDijkstra res = 
                    com.gardentwelve.controller.Dijkstra.calcularDesdeInaquito(model.getGrafoParroquias(), e.getParroquiaDestino());
                if (res.isEncontrado()) {
                    minutosTotales += res.getDistanciaTotalMinutos();
                } else {
                    minutosTotales += 30;
                }
            } else {
                minutosTotales += 30;
            }
        }
        
        horasRuta += (minutosTotales / 60.0);

        lblEntregas.setText(String.valueOf(cantidadEntregas));
        lblHoras.setText(String.format("%.1f h", horasRuta));

        double horasJornada = 8.0;
        if (horasRuta > horasJornada) {
            lblEstado.setText("SATURADO - Se excede la jornada");
            lblEstado.setForeground(GardenTheme.COLOR_ROJO_ERROR);
        } else if (horasRuta > horasJornada * 0.8) {
            lblEstado.setText("CARGA ALTA");
            lblEstado.setForeground(java.awt.Color.ORANGE);
        } else {
            lblEstado.setText("CARGA NORMAL");
            lblEstado.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        }
    }

    private List<Envio> obtenerEnviosAsignados() {
        List<Envio> asignados = new java.util.ArrayList<>();
        List<Envio> todosEnvios = model.getCola().listarTodos();

        for (Envio e : todosEnvios) {
            if (e.getRepartidor() != null && e.getRepartidor().getCedula().equals(repartidor.getCedula())) {
                asignados.add(e);
            }
        }

        if (asignados.isEmpty()) {
            for (Envio e : todosEnvios) {
                if (e.getEstado() == EstadoEnvio.EN_RUTA || e.getEstado() == EstadoEnvio.EN_DESPACHO) {
                    e.setRepartidor(repartidor);
                    asignados.add(e);
                    if (asignados.size() >= 3) break;
                }
            }
        }

        return asignados;
    }
}
