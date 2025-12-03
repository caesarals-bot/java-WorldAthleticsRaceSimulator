# World Athletics Race Simulator

![Java](https://img.shields.io/badge/Java-11%2B-blue?logo=java&logoColor=white)
![Swing](https://img.shields.io/badge/UI-Java%20Swing-orange)
![Concurrency](https://img.shields.io/badge/Concurrency-Threads-red)
![Architecture](https://img.shields.io/badge/Architecture-MVC-brightgreen)

Simulador de una carrera de atletismo desarrollado en Java que demuestra los principios de la programación concurrente (multihilo) y la arquitectura Modelo-Vista-Controlador (MVC). La aplicación renderiza la carrera en tiempo real utilizando una interfaz gráfica de Swing y, simultáneamente, registra los eventos en la consola.

---

##  Screenshots

*Ventana principal de la simulación con las barras de progreso de cada corredor.*
![Race Simulation GUI](https://i.imgur.com/gY9n1vj.png) 

*Ejemplo de la salida por consola que se genera en paralelo a la GUI.*
```
¡La carrera ha comenzado! Preparando corredores...
Corredor #2 ha iniciado la carrera (reacción: 156ms)
Corredor #1 ha iniciado la carrera (reacción: 432ms)
Corredor #3 ha iniciado la carrera (reacción: 879ms)
Corredor #2 está en el metro 10/100
Corredor #1 está en el metro 10/100
Corredor #2 está en el metro 20/100
...
¡¡¡Corredor #2 ha llegado a la meta!!!
```

---

## 🚀 Features

- **Simulación Concurrente:** Cada corredor es un hilo (`Thread`) independiente que compite por los recursos del sistema, lo que resulta en un orden de llegada no determinista.
- **Interfaz Gráfica Responsiva:** La GUI, construida con Java Swing, no se congela gracias a que la lógica de la carrera se ejecuta en hilos separados, liberando el Hilo de Despacho de Eventos (EDT).
- **Doble Salida (Dual Output):** El progreso de la carrera se visualiza tanto en las `JProgressBar` de la GUI como en los logs de la consola.
- **Arquitectura MVC:** El código está organizado siguiendo el patrón Modelo-Vista-Controlador para una clara separación de responsabilidades:
    - **Modelo:** `Runner` contiene la lógica y el estado de un atleta.
    - **Vista:** `RaceView` (consola) y `RaceGUIView` (GUI) se encargan de la presentación.
    - **Controlador:** `RaceController` orquesta la creación de los corredores y la inicialización de las vistas.
- **Feedback Visual:** Muestra un mensaje emergente (`JOptionPane`) cuando cada corredor completa la carrera.

---

## 🛠️ Tecnologías Utilizadas

- **Lenguaje:** Java 11
- **Interfaz Gráfica:** Java Swing
- **Concurrencia:** Java Threads

---

## 📂 Estructura del Proyecto

El proyecto sigue una estructura de paquetes estándar para aplicaciones Java, asegurando un código organizado y mantenible.

```
src/
└── com/
    └── worldathletics/
        └── race/
            ├── controller/
            │   └── RaceController.java   # Orquesta la simulación
            ├── main/
            │   └── Main.java             # Punto de entrada de la aplicación
            ├── model/
            │   └── Runner.java           # Lógica y estado del corredor (Thread)
            └── view/
                ├── RaceGUIView.java      # Vista de la interfaz gráfica (JFrame)
                └── RaceView.java         # Vista de la consola
```

---

## 🏁 Cómo Empezar

### Prerrequisitos

- Tener instalado el JDK (Java Development Kit) versión 11 o superior.

### Ejecución desde un IDE

1. Clona o descarga este repositorio.
2. Abre el proyecto en tu IDE de preferencia (Eclipse, IntelliJ IDEA, VS Code).
3. Navega al archivo `src/com/worldathletics/race/main/Main.java`.
4. Ejecuta el método `main()`.

### Ejecución desde la Terminal

1. **Compilar el código:**
   Navega hasta el directorio `src` y ejecuta el siguiente comando para compilar todos los archivos `.java`:
   ```sh
   javac com/worldathletics/race/main/Main.java com/worldathletics/race/controller/RaceController.java com/worldathletics/race/model/Runner.java com/worldathletics/race/view/RaceGUIView.java com/worldathletics/race/view/RaceView.java
   ```

2. **Ejecutar la aplicación:**
   Desde el directorio `src`, ejecuta el siguiente comando para iniciar el programa:
   ```sh
   java com.worldathletics.race.main.Main
   ```

---

## 🎓 Conceptos Clave Demostrados

Este proyecto es un excelente caso de estudio para los siguientes conceptos de ingeniería de software:

- **Programación Concurrente:**
    - Creación y gestión de hilos (`extends Thread`).
    - Uso de `Thread.start()` para iniciar un nuevo hilo de ejecución.
    - Pausa de hilos con `Thread.sleep()` para simular trabajo y ceder el control.
    - Sincronización con la UI a través de `SwingUtilities.invokeLater()` para garantizar la seguridad de los hilos en Swing.
- **Programación Orientada a Objetos (POO):**
    - **Encapsulación:** Los datos de cada corredor están protegidos dentro de la clase `Runner`.
    - **Herencia:** `Runner` hereda de `Thread` para adquirir comportamiento de hilo.
    - **Polimorfismo:** El método `run()` es una implementación específica del comportamiento del hilo.
- **Arquitectura de Software:**
    - Aplicación práctica del patrón **MVC** para desacoplar la lógica de negocio de la interfaz de usuario.
