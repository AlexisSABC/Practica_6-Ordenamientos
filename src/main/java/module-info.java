module work.practica_6ordenamientos {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.smartcardio;
    requires java.desktop;

    opens guiPack to javafx.fxml;
    exports guiPack;
}