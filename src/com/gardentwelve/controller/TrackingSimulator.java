package com.gardentwelve.controller;

import com.gardentwelve.view.gui.MainFrame;
import com.gardentwelve.view.gui.TrackingPanel;

import javax.swing.Timer;

/**
 * Simulador que avanza el estado del envío automáticamente
 * para demostrar la interactividad de la interfaz gráfica (US-1 y US-2).
 */
public class TrackingSimulator {

    private MainFrame mainFrame;
    private TrackingPanel trackingPanel;
    private Timer timer;

    // Estado simulado
    private int currentState = 0; // 0=Almacén, 1=En Ruta, 2=Entregado, 3=Error
    private double progress = 0.0;
    private int speed = 0;
    
    // Configuración
    private final int TIMER_DELAY = 100; // ms
    private int ticks = 0;

    public TrackingSimulator(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.trackingPanel = mainFrame.getTrackingPanel();
    }

    public void startSimulation() {
        // Inicializar UI con ID falso para la demo
        mainFrame.getHeaderPanel().setEnvioInfo("TRK-8472091A", "Juan Pérez");
        trackingPanel.updateTrackingState(0, 0.0, 0, "Esperando");

        timer = new Timer(TIMER_DELAY, e -> {
            ticks++;
            
            // Simular lógica de estados basada en el tiempo
            if (currentState == 0 && ticks > 30) {
                // Cambiar a En Ruta (3 segundos después de iniciar)
                currentState = 1;
                speed = 45;
            } else if (currentState == 1) {
                // Moviendo por la ruta
                progress += 0.005; // 0.5% por tick
                
                // Simular un error de red aleatorio temporal en mitad de la ruta
                if (progress > 0.4 && progress < 0.45 && ticks % 100 == 0) {
                    currentState = 3;
                    trackingPanel.showError();
                    timer.stop();
                    return; // Detener hasta que se reintente
                }
                
                if (progress >= 1.0) {
                    // Llegó al destino
                    progress = 1.0;
                    currentState = 2;
                    speed = 0;
                }
            }

            // Actualizar vista
            if (currentState == 1) {
                trackingPanel.updateTrackingState(1, progress, speed + (int)(Math.random()*5 - 2), "Despejado");
            } else if (currentState == 2) {
                trackingPanel.updateTrackingState(2, 1.0, 0, "Entregado");
                timer.stop(); // Fin simulación
            }
        });
        timer.start();
    }
    
    public void retryConnection() {
        if (currentState == 3) {
            currentState = 1; // Volver a ruta
            progress = 0.5; // Avanzar un poco para pasar la zona de error
            timer.start();
        }
    }
}
