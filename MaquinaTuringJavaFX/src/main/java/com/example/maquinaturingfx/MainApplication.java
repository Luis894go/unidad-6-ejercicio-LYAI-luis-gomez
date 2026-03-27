package com.example.maquinaturingfx;

import javafx.application.Application; // Clase base para aplicaciones JavaFX
import javafx.fxml.FXMLLoader;         // Permite cargar archivos FXML (interfaz)
import javafx.scene.Scene;             // Representa la escena (contenido visual)
import javafx.stage.Stage;             // Representa la ventana principal
public class MainApplication extends Application {

    // Método principal que se ejecuta al iniciar la aplicación
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApplication.class.getResource("/com/example/maquinaturingfx/view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 700, 700);
        stage.setTitle("Simulador de Máquina de Turing");

        stage.setScene(scene);

               stage.setMinWidth(800);
        stage.setMinHeight(560);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}