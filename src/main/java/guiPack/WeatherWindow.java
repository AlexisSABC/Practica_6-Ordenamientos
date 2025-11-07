package guiPack;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import logicPack.WeatherData;
import logicPack.WeatherSystem;

public class WeatherWindow {
    //Objeto logico
    private WeatherSystem weatherSystem;

    //Componentes de GUI
    private Pane root;

    //Inicializar ventana
    public WeatherWindow(){
        //Inicializar atributos
        weatherSystem = new WeatherSystem();
        root = new Pane();

        //Construir tabla de clima
        buildWeatherTable();
    }

    //Construir tabla de clima
    private void buildWeatherTable(){
        //Crear tabla
        TableView<WeatherData> weatherTable = new TableView<>();

        //Crear columnas
        TableColumn<WeatherData, String> dateCol = new TableColumn<>("Formatted \n Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("formattedDate"));
        dateCol.setPrefWidth(110);
        dateCol.setResizable(false);

        TableColumn<WeatherData, String> summaryCol = new TableColumn<>("Summary");
        summaryCol.setCellValueFactory(new PropertyValueFactory<>("summary"));
        summaryCol.setPrefWidth(110);
        summaryCol.setResizable(false);

        TableColumn<WeatherData, String> precipCol = new TableColumn<>("Precip \n Type");
        precipCol.setCellValueFactory(new PropertyValueFactory<>("precipType"));
        precipCol.setPrefWidth(110);
        precipCol.setResizable(false);

        TableColumn<WeatherData, String> temperatureCol = new TableColumn<>("Temperature \n (C)");
        temperatureCol.setCellValueFactory(new PropertyValueFactory<>("temperature"));
        temperatureCol.setPrefWidth(110);
        temperatureCol.setResizable(false);

        TableColumn<WeatherData, String> appTempCol = new TableColumn<>("Apparent \n Temperature \n (C)");
        appTempCol.setCellValueFactory(new PropertyValueFactory<>("apparentTemperature"));
        appTempCol.setPrefWidth(110);
        appTempCol.setResizable(false);

        TableColumn<WeatherData, String> humidityCol = new TableColumn<>("Humidity");
        humidityCol.setCellValueFactory(new PropertyValueFactory<>("humidity"));
        humidityCol.setPrefWidth(110);
        humidityCol.setResizable(false);

        TableColumn<WeatherData, String> windSpeedCol = new TableColumn<>("Wind \n Speed \n (km/h)");
        windSpeedCol.setCellValueFactory(new PropertyValueFactory<>("windSpeed"));
        windSpeedCol.setPrefWidth(110);
        windSpeedCol.setResizable(false);

        TableColumn<WeatherData, String> windBearingCol = new TableColumn<>("Wind \n Bearing \n (degrees)");
        windBearingCol.setCellValueFactory(new PropertyValueFactory<>("windBearing"));
        windBearingCol.setPrefWidth(110);
        windBearingCol.setResizable(false);

        TableColumn<WeatherData, String> visibilityCol = new TableColumn<>("Visibility \n (km)");
        visibilityCol.setCellValueFactory(new PropertyValueFactory<>("visibility"));
        visibilityCol.setPrefWidth(110);
        visibilityCol.setResizable(false);

        TableColumn<WeatherData, String> loudCoverCol = new TableColumn<>("Loud \n Cover");
        loudCoverCol.setCellValueFactory(new PropertyValueFactory<>("loudCover"));
        loudCoverCol.setPrefWidth(110);
        loudCoverCol.setResizable(false);

        TableColumn<WeatherData, String> pressureCol = new TableColumn<>("Pressure \n (millibars)");
        pressureCol.setCellValueFactory(new PropertyValueFactory<>("pressure"));
        pressureCol.setPrefWidth(110);
        pressureCol.setResizable(false);

        TableColumn<WeatherData, String> dailySummaryCol = new TableColumn<>("Daily \n Summary");
        dailySummaryCol.setCellValueFactory(new PropertyValueFactory<>("dailySummary"));
        dailySummaryCol.setPrefWidth(110);
        dailySummaryCol.setResizable(false);

        weatherTable.getColumns().addAll(dateCol, summaryCol, precipCol, temperatureCol);
        weatherTable.getColumns().addAll(appTempCol, humidityCol, windSpeedCol, windBearingCol);
        weatherTable.getColumns().addAll(visibilityCol, loudCoverCol, pressureCol, dailySummaryCol);
        root.getChildren().add(weatherTable);

        //Agregar datos
        String[] weatherData = weatherSystem.getWeatherData();
        int dataLength = weatherData.length;
        ObservableList<WeatherData> data = FXCollections.observableArrayList();

        for(int i = 1; i < 12; i++){
            String[] line = weatherData[i].split(",");
            data.add(new WeatherData(line[0], line[1], line[2], line[3], line[4], line[5], line[6], line[7], line[8], line[9], line[10], line[11]));
        }
        weatherTable.setItems(data);
    }

    //Devolver Pane
    public Pane getPane(){
        return root;
    }
}