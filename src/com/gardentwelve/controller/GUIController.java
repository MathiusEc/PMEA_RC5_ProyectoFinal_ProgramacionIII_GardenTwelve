package com.gardentwelve.controller;

import com.gardentwelve.view.gui.MainFrame;
import javax.swing.SwingUtilities;

/**
 * Controlador principal de la GUI.
 * Inicializa el frame principal y arranca los simuladores u otros controladores
 * específicos de paneles.
 */
public class GUIController {
    
    public void start() {
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
            
            // Inicializar el simulador para la vista por defecto (Rastreo)
            TrackingSimulator simulator = new TrackingSimulator(mainFrame);
            simulator.startSimulation();
        });
    }
}
