module com.example.maquinaturingfx {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.maquinaturingfx to javafx.fxml;
    exports com.example.maquinaturingfx;
}
