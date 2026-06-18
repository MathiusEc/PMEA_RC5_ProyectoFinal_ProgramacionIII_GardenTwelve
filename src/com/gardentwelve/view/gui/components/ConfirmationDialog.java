package com.gardentwelve.view.gui.components;

import com.gardentwelve.view.gui.theme.GardenTheme;
import javax.swing.*;
import java.awt.*;

public class ConfirmationDialog extends JDialog {

    private boolean confirmado = false;

    private ConfirmationDialog(Component padre, String titulo, String mensaje,
                               String btnConfirmar, String btnCancelar) {
        setTitle(titulo);
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(GardenTheme.COLOR_FONDO_PRINCIPAL);
        setLayout(new BorderLayout(10, 10));

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(GardenTheme.COLOR_FONDO_TARJETAS);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel icono = new JLabel("\u26A0", SwingConstants.CENTER);
        icono.setFont(new Font("SansSerif", Font.PLAIN, 48));
        icono.setForeground(GardenTheme.COLOR_ROJO_ERROR);

        JLabel lblMensaje = new JLabel(mensaje, SwingConstants.CENTER);
        lblMensaje.setFont(GardenTheme.FONT_REGULAR);
        lblMensaje.setForeground(GardenTheme.COLOR_TEXTO_PRINCIPAL);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        botones.setOpaque(false);

        GardenButton btnCerrar = new GardenButton(btnCancelar);
        btnCerrar.setPreferredSize(new Dimension(120, 35));
        btnCerrar.addActionListener(e -> {
            confirmado = false;
            dispose();
        });

        GardenButton btnConf = new GardenButton(btnConfirmar, true);
        btnConf.setPreferredSize(new Dimension(120, 35));
        btnConf.addActionListener(e -> {
            confirmado = true;
            dispose();
        });

        botones.add(btnCerrar);
        botones.add(btnConf);

        panel.add(icono, BorderLayout.NORTH);
        panel.add(lblMensaje, BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);

        add(panel, BorderLayout.CENTER);
        pack();
        setSize(350, 180);
        setLocationRelativeTo(padre);
    }

    public static boolean confirmar(Component padre, String titulo, String mensaje) {
        return confirmar(padre, titulo, mensaje, "Confirmar", "Cancelar");
    }

    public static boolean confirmar(Component padre, String titulo, String mensaje,
                                    String btnConfirmar, String btnCancelar) {
        ConfirmationDialog d = new ConfirmationDialog(padre, titulo, mensaje, btnConfirmar, btnCancelar);
        d.setVisible(true);
        return d.confirmado;
    }

    public static boolean confirmarEliminacion(Component padre, String entidad) {
        return confirmar(padre, "Confirmar Eliminacion",
                "Esta seguro de eliminar " + entidad + "?",
                "Eliminar", "Cancelar");
    }
}
