package com.gardentwelve.view.gui.theme;

import java.awt.Color;
import java.awt.Font;

public class GardenTheme {
    // Colores base
    public static final Color COLOR_FONDO_PRINCIPAL = Color.decode("#1E222B");
    public static final Color COLOR_FONDO_TARJETAS = Color.decode("#252930");
    public static final Color COLOR_VERDE_PRIMARIO = Color.decode("#00D26A");
    public static final Color COLOR_VERDE_OSCURO = Color.decode("#0A2B1C");
    public static final Color COLOR_ACENTO = Color.decode("#61AFEF");
    public static final Color COLOR_ROJO_ERROR = Color.decode("#FF4D4D");
    public static final Color COLOR_ALERTA = Color.decode("#FFA500");
    public static final Color COLOR_TEXTO_PRINCIPAL = Color.decode("#FFFFFF");
    public static final Color COLOR_TEXTO_SECUNDARIO = Color.decode("#8A94A6");
    public static final Color COLOR_RUTA_INACTIVA = Color.decode("#2A3441");
    
    // Fuentes (Fallback a SansSerif si Inter no está instalada en OS, pero usaremos SansSerif de base para evitar problemas multiplataforma)
    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 24);
    public static final Font FONT_SUBTITLE = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font FONT_REGULAR = new Font("SansSerif", Font.PLAIN, 12);
    public static final Font FONT_BOLD = new Font("SansSerif", Font.BOLD, 12);
    public static final Font FONT_LARGE_NUMBER = new Font("SansSerif", Font.BOLD, 36);
}
