package com.gardentwelve.view.gui;

import com.gardentwelve.view.gui.theme.GardenTheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

public class HeaderPanel extends JPanel {

    private JLabel idEnvioLabel;
    private JLabel nombreClienteLabel;
    private JLabel estadoGuardadoLabel;

    public HeaderPanel() {
        setLayout(new BorderLayout());
        setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        setPreferredSize(new Dimension(0, 80));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, GardenTheme.COLOR_FONDO_TARJETAS),
            BorderFactory.createEmptyBorder(15, 30, 15, 30)
        ));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Rastreo de Paquete");
        titleLabel.setFont(GardenTheme.FONT_TITLE);
        titleLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        JPanel idPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        idPanel.setOpaque(false);
        JLabel idPrefix = new JLabel("ID de Envio: ");
        idPrefix.setFont(GardenTheme.FONT_REGULAR);
        idPrefix.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        idEnvioLabel = new JLabel("#---");
        idEnvioLabel.setFont(GardenTheme.FONT_BOLD);
        idEnvioLabel.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        idPanel.add(idPrefix);
        idPanel.add(idEnvioLabel);

        leftPanel.add(titleLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(idPanel);

        add(leftPanel, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setOpaque(false);

        estadoGuardadoLabel = new JLabel("");
        estadoGuardadoLabel.setFont(GardenTheme.FONT_REGULAR);
        estadoGuardadoLabel.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        estadoGuardadoLabel.setVisible(false);

        JPanel clientTextPanel = new JPanel();
        clientTextPanel.setLayout(new BoxLayout(clientTextPanel, BoxLayout.Y_AXIS));
        clientTextPanel.setOpaque(false);

        JLabel clientPrefix = new JLabel("Cliente");
        clientPrefix.setFont(GardenTheme.FONT_REGULAR);
        clientPrefix.setForeground(GardenTheme.COLOR_TEXTO_SECUNDARIO);
        clientPrefix.setAlignmentX(JLabel.RIGHT_ALIGNMENT);

        nombreClienteLabel = new JLabel("---");
        nombreClienteLabel.setFont(GardenTheme.FONT_BOLD);
        nombreClienteLabel.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);
        nombreClienteLabel.setAlignmentX(JLabel.RIGHT_ALIGNMENT);

        clientTextPanel.add(clientPrefix);
        clientTextPanel.add(nombreClienteLabel);

        JLabel avatarLabel = new JLabel("\u263B");
        avatarLabel.setFont(GardenTheme.FONT_TITLE);
        avatarLabel.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);

        rightPanel.add(estadoGuardadoLabel);
        rightPanel.add(clientTextPanel);
        rightPanel.add(avatarLabel);

        add(rightPanel, BorderLayout.EAST);
    }

    public void setEnvioInfo(String codigoGuia, String nombreCliente) {
        idEnvioLabel.setText("#" + codigoGuia);
        nombreClienteLabel.setText(nombreCliente);
    }

    public void mostrarGuardado() {
        estadoGuardadoLabel.setText("\u2713 Guardado");
        estadoGuardadoLabel.setForeground(GardenTheme.COLOR_VERDE_PRIMARIO);
        estadoGuardadoLabel.setVisible(true);

        Timer timer = new Timer(2000, e -> estadoGuardadoLabel.setVisible(false));
        timer.setRepeats(false);
        timer.start();
    }
}
