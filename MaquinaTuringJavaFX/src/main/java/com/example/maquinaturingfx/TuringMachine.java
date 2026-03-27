package com.example.maquinaturingfx;

import java.util.HashMap;
import java.util.Map;

// Clase principal que simula el funcionamiento de una Máquina de Turing
public class TuringMachine {

    // Arreglo que representa la cinta de la máquina
    private final char[] tape;

    // Posición actual de la cabeza lectora sobre la cinta
    private int head;

    // Estado actual de la máquina
    private String currentState;

    // Estado de aceptación
    private final String acceptState;

    // Estado de rechazo
    private final String rejectState;

    // Mapa donde se guardan las transiciones de la máquina
    private final Map<String, Transition> transitions;

    // Variable para ir guardando el proceso paso a paso
    private final StringBuilder log;

    // Constructor: recibe la cadena de entrada
    public TuringMachine(String input) {

        // Se crea la cinta con espacio extra para que la cabeza pueda moverse
        tape = new char[input.length() + 12];

        // Se llena toda la cinta con símbolo vacío "_"
        for (int i = 0; i < tape.length; i++) {
            tape[i] = '_';
        }

        // Se coloca la cadena de entrada en la cinta, empezando desde la posición 5
        for (int i = 0; i < input.length(); i++) {
            tape[i + 5] = input.charAt(i);
        }

        // La cabeza inicia en la posición donde comienza la cadena
        head = 5;

        // Estado inicial de la máquina
        currentState = "q0";

        // Estados finales
        acceptState = "qa";
        rejectState = "qr";

        // Se inicializa el mapa de transiciones
        transitions = new HashMap<>();

        // Se inicializa el registro de pasos
        log = new StringBuilder();

        // Se cargan las reglas de transición
        loadTransitions();
    }

    // Método que carga las transiciones de la máquina
    private void loadTransitions() {

        // Si en q0 lee 1, permanece en q0, escribe 1 y avanza a la derecha
        transitions.put("q0,1", new Transition("q0", '1', 'R'));

        // Si en q0 lee un espacio vacío, acepta la cadena
        transitions.put("q0,_", new Transition("qa", '_', 'S'));

        // Si en q0 lee 0, rechaza la cadena
        transitions.put("q0,0", new Transition("qr", '0', 'S'));

        // Si encuentra letras minúsculas, rechaza
        for (char c = 'a'; c <= 'z'; c++) {
            transitions.put("q0," + c, new Transition("qr", c, 'S'));
        }

        // Si encuentra letras mayúsculas, rechaza
        for (char c = 'A'; c <= 'Z'; c++) {
            transitions.put("q0," + c, new Transition("qr", c, 'S'));
        }
    }

    // Método que ejecuta la simulación de la Máquina de Turing
    public boolean run() {

        // Se registra el inicio de la simulación
        log.append("=== INICIO DE LA SIMULACIÓN ===\n");

        // Se imprime el estado inicial de la cinta
        printTape();

        // Mientras no llegue a un estado final, la máquina sigue trabajando
        while (!currentState.equals(acceptState) && !currentState.equals(rejectState)) {

            // Obtiene el símbolo actual donde está la cabeza
            char currentSymbol = tape[head];

            // Forma la clave para buscar la transición
            String key = currentState + "," + currentSymbol;

            // Busca la transición en el mapa
            Transition transition = transitions.get(key);

            // Si no existe transición, se rechaza automáticamente
            if (transition == null) {
                log.append("No existe transición para el estado ")
                        .append(currentState)
                        .append(" con símbolo '")
                        .append(currentSymbol)
                        .append("'.\n");
                currentState = rejectState;
                break;
            }

            // Guarda en el log el paso actual
            log.append("Lee: '").append(currentSymbol)
                    .append("' | Estado actual: ").append(currentState)
                    .append(" | Nuevo estado: ").append(transition.getNextState())
                    .append(" | Movimiento: ").append(transition.getMove())
                    .append("\n");

            // Escribe el símbolo en la cinta
            tape[head] = transition.getWriteSymbol();

            // Cambia al nuevo estado
            currentState = transition.getNextState();

            // Mueve la cabeza según la transición
            switch (transition.getMove()) {
                case 'R' -> head++; // mueve a la derecha
                case 'L' -> head--; // mueve a la izquierda
                default -> {
                    // si es S, se queda en la misma posición
                }
            }

            // Imprime el estado actual de la cinta después del movimiento
            printTape();
        }

        // Se registra el fin de la simulación
        log.append("=== FIN DE LA SIMULACIÓN ===\n");

        // Devuelve true si terminó en aceptación
        return currentState.equals(acceptState);
    }

    // Método que imprime el contenido de la cinta en el log
    private void printTape() {
        log.append("Cinta: ");

        // Muestra todos los símbolos de la cinta
        for (char c : tape) {
            log.append(c).append(' ');
        }

        log.append("\n       ");

        // Marca con ^ la posición actual de la cabeza
        for (int i = 0; i < tape.length; i++) {
            log.append(i == head ? "^ " : "  ");
        }

        // Muestra el estado actual
        log.append("\nEstado actual: ").append(currentState).append("\n");
        log.append("----------------------------------------\n");
    }

    // Método para obtener todo el texto del proceso
    public String getLog() {
        return log.toString();
    }
}