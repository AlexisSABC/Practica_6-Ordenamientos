package guiPack;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import logicPack.WeatherSystem;

public class GraphicWindow {
    //Objeto logico
    private WeatherSystem weatherSystem;

    //Objetos graficos
    private Pane root;
    private Button temperatureButton;
    private Button appTemperatureButton;
    private Button humidityButton;
    private Button windSpeedButton;
    private Button windBearingButton;
    private Button visibilityButton;
    private Button loudCoverButton;
    private Button pressureButton;

    //Inicializar
    public GraphicWindow(WeatherSystem logicObj){
        //Inicializar atributos
        this.weatherSystem = logicObj;
        root = new Pane();

        //Inicializar botones
        buildButtons();
    }

    //Inicializar botones
    private void buildButtons(){
        //Controlar dimensiones y pocisiones
        int width = 300;
        int height = 60;
        int x = 20;
        int y = 20;

        //Componentes
        temperatureButton = new ButtonBase(width, height, x ,y).getButton();
        temperatureButton.setText("Temperatura");

        appTemperatureButton = new ButtonBase(width, height, x, y + height + 10).getButton();
        appTemperatureButton.setText("Temperatura aparente");

        humidityButton = new ButtonBase(width, height, x, y + (height * 2) + 20).getButton();
        humidityButton.setText("Humedad");

        windSpeedButton = new ButtonBase(width, height, x, y + (height * 3) + 30).getButton();
        windSpeedButton.setText("Velocidad de viento");

        windBearingButton = new ButtonBase(width, height, x, y + (height * 4) + 40).getButton();
        windBearingButton.setText("Rodamiento de viento");

        visibilityButton = new ButtonBase(width, height, x, y + (height * 5) + 50).getButton();
        visibilityButton.setText("Visibilidad");

        loudCoverButton = new ButtonBase(width, height, x, y + (height * 6) + 60).getButton();
        loudCoverButton.setText("Cubierta de nubes");

        pressureButton = new ButtonBase(width, height, x, y + (height * 7) + 70).getButton();
        pressureButton.setText("Presion");

        //Agregar a Pane
        root.getChildren().addAll(temperatureButton, appTemperatureButton, humidityButton, windSpeedButton, windBearingButton, visibilityButton, loudCoverButton, pressureButton);

        //Eventos de botones
        temperatureButton.setOnAction(e -> {
            openGraphicWindow(e, "temperatura", 1);
        });

        appTemperatureButton.setOnAction(e -> {
            openGraphicWindow(e, "temperatura aparente", 2);
        });

        humidityButton.setOnAction(e -> {
            openGraphicWindow(e, "humedad", 3);
        });

        windSpeedButton.setOnAction(e -> {
            openGraphicWindow(e, "velocidad de viento", 4);
        });

        windBearingButton.setOnAction(e -> {
            openGraphicWindow(e, "rodamiento de viento", 5);
        });

        visibilityButton.setOnAction(e -> {
            openGraphicWindow(e, "visibilidad", 6);
        });

        loudCoverButton.setOnAction(e -> {
            openGraphicWindow(e, "cubierta de nubes", 7);
        });

        pressureButton.setOnAction(e -> {
            openGraphicWindow(e, "presion", 8);
        });
    }

    //Crear ventana de grafico
    private void openGraphicWindow(ActionEvent e, String title, int sortID){
        Stage graphicStage = new Stage();
        graphicStage.initModality(Modality.WINDOW_MODAL);
        graphicStage.initOwner(((Node)e.getSource()).getScene().getWindow());

        Pane root = new Pane();
        root.setStyle("-fx-background-color: gray;");

        Scene scene = new Scene(root, 340, 600);
        graphicStage.setTitle("Practica 6 - Graficas de " + title);
        graphicStage.setScene(scene);
        graphicStage.setResizable(false);
        graphicStage.show();
    }

    //Devolver Pane
    public Pane getPane(){
        return root;
    }
}