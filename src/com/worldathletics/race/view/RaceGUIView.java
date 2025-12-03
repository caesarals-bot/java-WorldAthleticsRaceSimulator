package com.worldathletics.race.view;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Gestiona la interfaz gráfica (GUI) de la simulación de la carrera.
 * Utiliza Swing para mostrar el progreso de los corredores en tiempo real.
 */
public class RaceGUIView extends JFrame {

    // Un mapa para asociar el ID de un corredor con su barra de progreso.
    // La clave es el ID del corredor (Integer), el valor es el componente JProgressBar.
    private final Map<Integer, JProgressBar> progressBars = new HashMap<>();

    /**
     * Constructor de la vista gráfica.
     * @param numberOfRunners El número de corredores para los que se deben crear barras de progreso.
     */
    public RaceGUIView(int numberOfRunners) {
        setTitle("World Athletics Race Simulator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Usamos un GridLayout para que cada corredor ocupe una fila.
        setLayout(new GridLayout(numberOfRunners, 1, 5, 5));

        // Bucle para crear los componentes de cada corredor.
        for (int i = 1; i <= numberOfRunners; i++) {
            // Creamos la barra de progreso. El rango es de 0 a 100 (porcentaje).
            JProgressBar progressBar = new JProgressBar(0, 100);
            progressBar.setStringPainted(true); // Muestra el "X%" en la barra.
            
            // Creamos un panel para agrupar la etiqueta y la barra.
            JPanel runnerPanel = new JPanel(new BorderLayout(5, 0));
            runnerPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            runnerPanel.add(new JLabel("Corredor #" + i), BorderLayout.WEST);
            runnerPanel.add(progressBar, BorderLayout.CENTER);

            // Añadimos el panel del corredor a la ventana principal.
            add(runnerPanel);
            // Guardamos la barra en el mapa para poder acceder a ella más tarde.
            progressBars.put(i, progressBar);
        }

        pack(); // Ajusta el tamaño de la ventana al de sus componentes.
        setLocationRelativeTo(null); // Centra la ventana en la pantalla.
    }

    /**
     * Actualiza el progreso de la barra de un corredor específico.
     * Este método es seguro para ser llamado desde otros hilos (como los Runner).
     * @param runnerId El ID del corredor cuya barra se debe actualizar.
     * @param progress El nuevo valor de progreso (entre 0 y 100).
     */
    public void updateProgress(int runnerId, int progress) {
        JProgressBar progressBar = progressBars.get(runnerId);
        if (progressBar != null) {
            // SwingUtilities.invokeLater asegura que la actualización de la GUI
            // se ejecute en el hilo de despacho de eventos (Event Dispatch Thread - EDT).
            // Esto es VITAL para evitar problemas de concurrencia con Swing.
            SwingUtilities.invokeLater(() -> progressBar.setValue(progress));
        }
    }

    /**
     * Muestra un mensaje emergente (Pop-up) al finalizar la carrera un corredor.
     * @param runnerId El ID del corredor que ha finalizado.
     */
    public void showFinishMessage(int runnerId) {
        String message = "¡El corredor #" + runnerId + " ha llegado a la meta!";
        SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this, message, "Carrera Finalizada", JOptionPane.INFORMATION_MESSAGE));
    }
}
