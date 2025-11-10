package guiPack;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import logicPack.WeatherData;
import logicPack.WeatherSystem;

public class WeatherWindow {
    //Objeto logico
    private WeatherSystem weatherSystem;

    //Objetos grafcos
    private Button graphicButton;

    //Componentes de GUI
    private Pane root;

    //Inicializar ventana
    public WeatherWindow(){
        //Inicializar atributos
        weatherSystem = new WeatherSystem();
        root = new Pane();

        //Construir tabla de clima (y ventana principal)
        buildWeatherTable();
    }

    //Construir tabla de clima
    private void buildWeatherTable(){
        //Crear tabla
        TableView<WeatherData> weatherTable = new TableView<>();
        weatherTable.setPrefWidth(1200);
        weatherTable.setPrefHeight(500);

        //Crear columnas
        TableColumn<WeatherData, String> dateCol = new TableColumn<>("Formatted \n Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("formattedDate"));
        dateCol.setPrefWidth(210);

        TableColumn<WeatherData, String> summaryCol = new TableColumn<>("Summary");
        summaryCol.setCellValueFactory(new PropertyValueFactory<>("summary"));
        summaryCol.setPrefWidth(110);

        TableColumn<WeatherData, String> precipCol = new TableColumn<>("Precip \n Type");
        precipCol.setCellValueFactory(new PropertyValueFactory<>("precipType"));
        precipCol.setPrefWidth(70);

        TableColumn<WeatherData, String> temperatureCol = new TableColumn<>("Temperature \n (C)");
        temperatureCol.setCellValueFactory(new PropertyValueFactory<>("temperature"));
        temperatureCol.setPrefWidth(140);

        TableColumn<WeatherData, String> appTempCol = new TableColumn<>("Apparent \n Temperature \n (C)");
        appTempCol.setCellValueFactory(new PropertyValueFactory<>("apparentTemperature"));
        appTempCol.setPrefWidth(140);

        TableColumn<WeatherData, String> humidityCol = new TableColumn<>("Humidity");
        humidityCol.setCellValueFactory(new PropertyValueFactory<>("humidity"));
        humidityCol.setPrefWidth(70);

        TableColumn<WeatherData, String> windSpeedCol = new TableColumn<>("Wind \n Speed \n (km/h)");
        windSpeedCol.setCellValueFactory(new PropertyValueFactory<>("windSpeed"));
        windSpeedCol.setPrefWidth(140);

        TableColumn<WeatherData, String> windBearingCol = new TableColumn<>("Wind \n Bearing \n (degrees)");
        windBearingCol.setCellValueFactory(new PropertyValueFactory<>("windBearing"));
        windBearingCol.setPrefWidth(70);

        TableColumn<WeatherData, String> visibilityCol = new TableColumn<>("Visibility \n (km)");
        visibilityCol.setCellValueFactory(new PropertyValueFactory<>("visibility"));
        visibilityCol.setPrefWidth(140);

        TableColumn<WeatherData, String> loudCoverCol = new TableColumn<>("Loud \n Cover");
        loudCoverCol.setCellValueFactory(new PropertyValueFactory<>("cloudCover"));
        loudCoverCol.setPrefWidth(70);

        TableColumn<WeatherData, String> pressureCol = new TableColumn<>("Pressure \n (millibars)");
        pressureCol.setCellValueFactory(new PropertyValueFactory<>("pressure"));
        pressureCol.setPrefWidth(70);

        TableColumn<WeatherData, String> dailySummaryCol = new TableColumn<>("Daily \n Summary");
        dailySummaryCol.setCellValueFactory(new PropertyValueFactory<>("dailySummary"));
        dailySummaryCol.setPrefWidth(360);

        weatherTable.getColumns().addAll(dateCol, summaryCol, precipCol, temperatureCol);
        weatherTable.getColumns().addAll(appTempCol, humidityCol, windSpeedCol, windBearingCol);
        weatherTable.getColumns().addAll(visibilityCol, loudCoverCol, pressureCol, dailySummaryCol);

        //Agregar datos
        String[] weatherData = weatherSystem.getWeatherData();
        int dataLength = weatherData.length;
        ObservableList<WeatherData> data = FXCollections.observableArrayList();

        for(int i = 1; i < dataLength; i++){
            String[] line = weatherData[i].split(",");
            data.add(new WeatherData(line[0], line[1], line[2], line[3], line[4], line[5], line[6], line[7], line[8], line[9], line[10], line[11]));
        }

        weatherTable.setItems(data);
        root.getChildren().add(weatherTable);

        //Boton para menu de graficas
        graphicButton = new ButtonBase(500, 70, ((1200 - 500) / 2), 515).getButton();
        graphicButton.setText("Opciones de ordenamiento");
        root.getChildren().add(graphicButton);

        graphicButton.setOnAction(e -> {
            Stage graphicStage = new Stage();
            graphicStage.initModality(Modality.WINDOW_MODAL);
            graphicStage.initOwner(((Node)e.getSource()).getScene().getWindow());

            Pane root = new GraphicWindow(weatherSystem).getPane();
            root.setStyle("-fx-background-color: gray;");

            Scene scene = new Scene(root, 340, 600);
            graphicStage.setTitle("Practica 6 - Graficas de ordenamiento");
            graphicStage.setScene(scene);
            graphicStage.setResizable(false);
            graphicStage.show();
        });
    }

    //Devolver Pane
    public Pane getPane(){
        return root;
    }
}