package com.example.maquinaturingfx;
// Clase que representa una transición de la Máquina de Turing
public class Transition {
    // Estado al que se moverá la máquina después de la transición
    private final String nextState;
    // Símbolo que se escribirá en la cinta
    private final char writeSymbol;
    // Movimiento de la cabeza lectora:
    // 'L' = izquierda, 'R' = derecha, 'S' = quedarse
    private final char move;
    // Constructor: inicializa los valores de la transición
    public Transition(String nextState, char writeSymbol, char move) {
        this.nextState = nextState;
        this.writeSymbol = writeSymbol;
        this.move = move;
    }
    // Método que devuelve el siguiente estado
    public String getNextState() {
        return nextState;
    }
    // Método que devuelve el símbolo que se escribirá en la cinta
    public char getWriteSymbol() {
        return writeSymbol;
    }

    // Método que devuelve el movimiento de la cabeza
    public char getMove() {
        return move;
    }
}