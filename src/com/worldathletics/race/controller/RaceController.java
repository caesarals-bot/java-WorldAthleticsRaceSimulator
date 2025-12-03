package com.worldathletics.race.controller;

import com.worldathletics.race.model.Runner;
import com.worldathletics.race.view.RaceGUIView;
import com.worldathletics.race.view.RaceView;

/**
 * Orquesta la simulación de la carrera, creando y gestionando los corredores.
 * Es el intermediario entre el modelo (Runner) y las vistas.
 */
public class RaceController {

    /**
     * Define el número de corredores que participarán en la carrera.
     */
    private static final int NUMBER_OF_RUNNERS = 3;

    /**
     * Inicia la simulación de la carrera, configurando tanto la GUI como la consola.
     */
    public void startRace() {
        // --- Vista de Consola ---
        // Mantenemos la vista de consola para el logging, como piden las reglas (Dual Output).
        RaceView consoleView = new RaceView();
        consoleView.showMessage("¡La carrera ha comenzado! Preparando corredores...");

        // --- Vista Gráfica (GUI) ---
        // 1. Se crea la instancia de la ventana principal de la GUI.
        RaceGUIView guiView = new RaceGUIView(NUMBER_OF_RUNNERS);
        // 2. Se hace visible la ventana para que el usuario pueda verla.
        guiView.setVisible(true);

        // Bucle para crear y lanzar cada hilo de corredor.
        for (int i = 1; i <= NUMBER_OF_RUNNERS; i++) {
            // Se crea un nuevo Runner pasándole AMBAS vistas.
            // NOTA: Esto dará un error de compilación hasta que modifiquemos el constructor de Runner.
            Runner runner = new Runner(i, consoleView, guiView);

            // Se inicia el hilo del corredor.
            runner.start();
        }
    }
}
