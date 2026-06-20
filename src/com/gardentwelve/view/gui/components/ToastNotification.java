package com.gardentwelve.view.gui.components;

import com.gardentwelve.view.gui.theme.GardenTheme;
import javax.swing.*;
import java.awt.*;

public class ToastNotification {

    public enum Tipo { SUCCESS, ERROR, INFO, WARNING }

    public static void mostrar(JComponent padre, String mensaje, Tipo tipo) {
        mostrar(padre, mensaje, tipo, 2500);
    }

    public static void mostrar(JComponent padre, String mensaje, Tipo tipo, int duracionMs) {
        Color bgColor;
        String icono;

        switch (tipo) {
            case SUCCESS:
                bgColor = GardenTheme.COLOR_VERDE_PRIMARIO;
                icono = "\u2713";
                break;
            case ERROR:
                bgColor = GardenTheme.COLOR_ROJO_ERROR;
                icono = "\u2717";
                break;
            case INFO:
                bgColor = GardenTheme.COLOR_FONDO_TARJETAS;
                icono = "\u2139";
                break;
            case WARNING:
                bgColor = Color.decode("#FFA500");
                icono = "\u26A0";
                break;
            default:
                bgColor = GardenTheme.COLOR_FONDO_TARJETAS;
                icono = "";
        }

        JDialog toast = new JDialog();
        toast.setUndecorated(true);
        toast.setAlwaysOnTop(true);

        JPanel panel = new JPanel(new BorderLayout(10, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bgColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));

        JLabel lblIcono = new JLabel(icono);
        lblIcono.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblIcono.setForeground(tipo == Tipo.INFO || tipo == Tipo.WARNING
                ? GardenTheme.COLOR_TEXTO_PRINCIPAL : GardenTheme.COLOR_FONDO_PRINCIPAL);

        JLabel lblMsg = new JLabel(mensaje);
        lblMsg.setFont(GardenTheme.FONT_BOLD);
        lblMsg.setForeground(tipo == Tipo.INFO || tipo == Tipo.WARNING
                ? GardenTheme.COLOR_TEXTO_PRINCIPAL : GardenTheme.COLOR_FONDO_PRINCIPAL);

        if (!icono.isEmpty()) {
            panel.add(lblIcono, BorderLayout.WEST);
        }
        panel.add(lblMsg, BorderLayout.CENTER);

        toast.setContentPane(panel);
        toast.pack();

        Point p = padre.getLocationOnScreen();
        int x = p.x + padre.getWidth() - toast.getWidth() - 20;
        int y = p.y + padre.getHeight() - toast.getHeight() - 20;
        toast.setLocation(x, y);
        toast.setVisible(true);

        new Timer(duracionMs, e -> toast.dispose()).start();
    }
}
