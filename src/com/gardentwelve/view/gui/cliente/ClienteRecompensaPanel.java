package com.gardentwelve.view.gui.cliente;

import com.gardentwelve.app.AppModel;
import com.gardentwelve.model.Cliente;
import com.gardentwelve.model.Envio;
import com.gardentwelve.model.EstadoEnvio;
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

public class ClienteRecompensaPanel extends JPanel {

    private final AppModel model;
    private final Cliente cliente;
    private JLabel lblPuntos;
    private JLabel lblNivel;
    private JLabel lblProgreso;

    public ClienteRecompensaPanel(AppModel model, Cliente cliente) {
        this.model = model;
        this.cliente = cliente;
        setLayout(new BorderLayout(20, 20));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Sistema de Recompensas");
        titulo.setFont(GardenTheme.FONT_TITLE);
        titulo.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        add(titulo, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);

        GardenCard puntosCard = new GardenCard(15);
        puntosCard.setLayout(new BoxLayout(puntosCard, BoxLayout.Y_AXIS));
        puntosCard.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        puntosCard.setMaximumSize(new Dimension(500, 150));

        JLabel puntosTitle = new JLabel("TUS PUNTOS");
        puntosTitle.setFont(GardenTheme.FONT_BOLD);
        puntosTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        lblPuntos = new JLabel("0");
        lblPuntos.setFont(GardenTheme.FONT_LARGE_NUMBER);
        lblPuntos.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);

        puntosCard.add(puntosTitle);
        puntosCard.add(Box.createVerticalStrut(10));
        puntosCard.add(lblPuntos);

        GardenCard nivelCard = new GardenCard(15);
        nivelCard.setLayout(new BoxLayout(nivelCard, BoxLayout.Y_AXIS));
        nivelCard.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        nivelCard.setMaximumSize(new Dimension(500, 150));

        JLabel nivelTitle = new JLabel("TU NIVEL");
        nivelTitle.setFont(GardenTheme.FONT_BOLD);
        nivelTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        lblNivel = new JLabel("Bronce");
        lblNivel.setFont(GardenTheme.FONT_TITLE);
        lblNivel.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);

        nivelCard.add(nivelTitle);
        nivelCard.add(Box.createVerticalStrut(10));
        nivelCard.add(lblNivel);

        GardenCard progresoCard = new GardenCard(15);
        progresoCard.setLayout(new BoxLayout(progresoCard, BoxLayout.Y_AXIS));
        progresoCard.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        progresoCard.setMaximumSize(new Dimension(500, 200));

        JLabel progresoTitle = new JLabel("PROGRESO AL SIGUIENTE NIVEL");
        progresoTitle.setFont(GardenTheme.FONT_BOLD);
        progresoTitle.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);

        lblProgreso = new JLabel("0/100 puntos");
        lblProgreso.setFont(GardenTheme.FONT_SUBTITLE);
        lblProgreso.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        progresoCard.add(progresoTitle);
        progresoCard.add(Box.createVerticalStrut(10));
        progresoCard.add(lblProgreso);

        contentPanel.add(puntosCard);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(nivelCard);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(progresoCard);

        add(contentPanel, BorderLayout.CENTER);

        actualizar();
    }

    public void actualizar() {
        int puntos = calcularPuntos();
        lblPuntos.setText(String.valueOf(puntos));

        String nivel = determinarNivel(puntos);
        lblNivel.setText(nivel);

        int puntosSiguienteNivel = getPuntosSiguienteNivel(nivel);
        int puntosActuales = puntos;
        lblProgreso.setText(puntosActuales + "/" + puntosSiguienteNivel + " puntos");
    }

    private int calcularPuntos() {
        int puntos = 0;
        List<Envio> enviosCliente = obtenerEnviosCliente();

        for (Envio e : enviosCliente) {
            if (e.getEstado() == EstadoEnvio.ENTREGADO) {
                puntos += 10;
            }
        }

        return puntos;
    }

    private String determinarNivel(int puntos) {
        if (puntos >= 500) return "Platino";
        if (puntos >= 200) return "Oro";
        if (puntos >= 100) return "Plata";
        return "Bronce";
    }

    private int getPuntosSiguienteNivel(String nivel) {
        switch (nivel) {
            case "Bronce": return 100;
            case "Plata": return 200;
            case "Oro": return 500;
            case "Platino": return 1000;
            default: return 100;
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
