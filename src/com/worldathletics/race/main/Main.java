package com.worldathletics.race.main;

import com.worldathletics.race.controller.RaceController;

public class Main {
    /**
     * Punto de entrada de la aplicación (Entry Point).
     *
     * Su única responsabilidad es crear el controlador principal e iniciar la simulación.
     * Esto mantiene a la clase Main simple y desacoplada de la lógica de la carrera.
     *
     * @param args Argumentos de línea de comandos (no se utilizan en esta aplicación).
     */
    public static void main(String[] args) {
        // 1. Se crea una instancia del RaceController.
        //    El controlador es el "cerebro" que orquestará toda la simulación.
        RaceController raceController = new RaceController();

        // 2. Se invoca el método startRace() para dar comienzo a la carrera.
        raceController.startRace();
    }
}
