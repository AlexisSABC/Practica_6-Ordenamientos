package guiPack;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainGUI extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Pane root = new WeatherWindow().getPane();
        root.setStyle("-fx-background-color: gray;");

        Scene scene = new Scene(root, 1200, 600);
        stage.setTitle("Practica 6 - Ordenamientos y clima");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setOnCloseRequest(e -> {
            Platform.exit();
            System.exit(0);
        });
        stage.show();
    }
}