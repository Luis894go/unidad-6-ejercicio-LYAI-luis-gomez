package com.example.maquinaturingfx;

// Importamos anotación y componentes de JavaFX
import javafx.fxml.FXML;                  // Permite conectar elementos del FXML con el código
import javafx.scene.control.Label;       // Etiquetas de texto
import javafx.scene.control.TextArea;    // Área de texto grande
import javafx.scene.control.TextField;   // Campo de texto de entrada

// Controlador principal que maneja la lógica de la interfaz
public class MainController {

    // Campo donde el usuario escribe la cadena a evaluar
    @FXML
    private TextField txtCadena;

    // Área donde se muestra el proceso paso a paso de la máquina
    @FXML
    private TextArea txtProceso;

    // Etiqueta donde se muestra el resultado (aceptada o rechazada)
    @FXML
    private Label lblResultado;

    // Etiqueta con la descripción del funcionamiento de la máquina
    @FXML
    private Label lblDescripcion;

    // Método que se ejecuta automáticamente al iniciar la interfaz
    @FXML
    public void initialize() {

        // Se muestra una descripción de qué hace la máquina de Turing
        lblDescripcion.setText(
                "Esta máquina acepta cadenas formadas únicamente por el símbolo 1.\n"
        );
    }

    // Método que se ejecuta al presionar el botón "Evaluar"
    @FXML
    private void evaluarCadena() {

        // Se obtiene la cadena ingresada (si es null se convierte en vacío)
        String entrada = txtCadena.getText() == null ? "" : txtCadena.getText().trim();

        // Si no se ingresó nada, muestra mensaje y limpia proceso
        if (entrada.isEmpty()) {
            lblResultado.setText("Ingresa una cadena.");
            txtProceso.setText("");
            return; // termina el método
        }

        // Se crea una instancia de la Máquina de Turing con la entrada
        TuringMachine maquina = new TuringMachine(entrada);

        // Se ejecuta la máquina (simulación)
        boolean aceptada = maquina.run();

        // Se muestra el proceso paso a paso en pantalla
        txtProceso.setText(maquina.getLog());

        // Se muestra el resultado final
        if (aceptada) {
            lblResultado.setText("Resultado: CADENA ACEPTADA");
        } else {
            lblResultado.setText("Resultado: CADENA RECHAZADA");
        }
    }

    // Método que se ejecuta al presionar el botón "Limpiar"
    @FXML
    private void limpiarCampos() {

        // Limpia todos los campos de la interfaz
        txtCadena.clear();
        txtProceso.clear();

        // Reinicia el resultado
        lblResultado.setText("Resultado: ");
    }
}