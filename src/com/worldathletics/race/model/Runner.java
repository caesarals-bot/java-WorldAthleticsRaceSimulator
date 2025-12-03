package com.worldathletics.race.model;

import com.worldathletics.race.view.RaceGUIView;
import com.worldathletics.race.view.RaceView;

/**
 * Representa a un atleta que participa en la carrera.
 * Cada instancia de Runner es un hilo de ejecución independiente.
 */
public class Runner extends Thread {

    private static final int RACE_DISTANCE = 100;

    private final int runnerId;
    private final RaceView consoleView; // Vista para la salida por consola.
    private final RaceGUIView guiView;   // Vista para la interfaz gráfica.

    /**
     * Constructor para crear un nuevo corredor.
     * @param runnerId El ID único para este corredor.
     * @param consoleView La vista para mostrar la salida en consola.
     * @param guiView La vista para actualizar la GUI.
     */
    public Runner(int runnerId, RaceView consoleView, RaceGUIView guiView) {
        this.runnerId = runnerId;
        this.consoleView = consoleView;
        this.guiView = guiView;
    }

    @Override
    public void run() {
        try {
            // 1. Simular tiempo de reacción
            int reactionTime = (int) (Math.random() * 1001);
            Thread.sleep(reactionTime);
            consoleView.showMessage("Corredor #" + runnerId + " ha iniciado la carrera (reacción: " + reactionTime + "ms)");

            // 2. Simular progreso de la carrera
            for (int distance = 1; distance <= RACE_DISTANCE; distance++) {
                // Simula el tiempo que tarda en recorrer un metro.
                int stepTime = (int) (Math.random() * 51);
                Thread.sleep(stepTime);

                // --- Actualización de la GUI ---
                // Se actualiza la barra de progreso en la interfaz gráfica.
                guiView.updateProgress(runnerId, distance);

                // Informar del progreso en consola cada 10 metros.
                if (distance % 10 == 0) {
                    consoleView.showMessage("Corredor #" + runnerId + " está en el metro " + distance + "/" + RACE_DISTANCE);
                }
            }

            // 3. Anunciar la llegada a la meta
            consoleView.showMessage("¡¡¡Corredor #" + runnerId + " ha llegado a la meta!!!");
            
            // --- Mensaje final en la GUI ---
            // Muestra un pop-up para indicar que este corredor ha terminado.
            guiView.showFinishMessage(runnerId);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
