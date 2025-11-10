package guiPack;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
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
        //Realizar ordenamientos
        weatherSystem.sortData(sortID);

        //Recuperar datos de tiempo y nombres
        long[] sortTimes = weatherSystem.getSortTimes();
        String[] sortNames = {"Quick Sort", "Merge Sort", "Shell Sort", "Selection Sort", "Radix Sort", "Sort", "Parallel Sort"};

        //Crear ventana
        Stage graphicStage = new Stage();
        graphicStage.initModality(Modality.WINDOW_MODAL);
        graphicStage.initOwner(((Node)e.getSource()).getScene().getWindow());

        Pane root = new Pane();
        buildSortGraphs(root, sortTimes, sortNames);

        Scene scene = new Scene(root, 970, 600);
        graphicStage.setTitle("Practica 6 - Graficas de " + title);
        graphicStage.setScene(scene);
        graphicStage.setResizable(false);
        graphicStage.show();
    }

    //Construir graficas
    private void buildSortGraphs(Pane root, long[] data, String[] names){
        //Eje X y Y
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Metodos de ordenamiento");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Nanosegundos");

        //Crear el BarChart
        BarChart<String, Number> sortGraph = new BarChart<>(xAxis, yAxis);

        // Crear una serie de datos
        XYChart.Series<String, Number> dataSeries = new XYChart.Series<>();

        // Añadir los datos al gráfico
        for (int i = 0; i < data.length; i++) {
            dataSeries.getData().add(new XYChart.Data<>(names[i], data[i]));
        }

        //Agregar estilos
        sortGraph.setLegendVisible(false);
        sortGraph.setTitle("Tiempos de metodos de ordenamiento");
        sortGraph.setLayoutX(20);
        sortGraph.setLayoutY(20);
        sortGraph.setPrefSize(760, 560);
        sortGraph.setStyle(
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;");

        xAxis.lookup(".axis-label").setStyle(
                "-fx-translate-y: 15px; " +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        yAxis.lookup(".axis-label").setStyle(
                "-fx-translate-x: -20px;" +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        sortGraph.getData().add(dataSeries);
        root.getChildren().add(sortGraph);

        VBox barOptionsContainer = new VBox(5);
        barOptionsContainer.setLayoutX(785);
        barOptionsContainer.setLayoutY(160);

        //Agregar Botones para mostrar u ocultar graficas
        for (int i = 0; i < dataSeries.getData().size(); i++) {
            XYChart.Data<String, Number> barData = dataSeries.getData().get(i);
            CheckBox checkBar = new CheckBox(barData.getXValue());

            checkBar.setSelected(true);
            checkBar.setStyle(
                    "-fx-font-size: 18px;" +
                    "-fx-font-weight: bold;");

            checkBar.selectedProperty().addListener((obs, wasSelected, isSelected) -> {
                Node node = barData.getNode();
                if (node != null) {
                    node.setVisible(isSelected);
                }

                //Recalcular el eje Y en funcion de las barras visibles
                double maxVisible = 0;
                for (XYChart.Data<String, Number> d : dataSeries.getData()) {
                    Node n = d.getNode();
                    if (n != null && n.isVisible()) {
                        maxVisible = Math.max(maxVisible, d.getYValue().doubleValue());
                    }
                }

                //Evitar que el valor maximo sea 0
                if (maxVisible == 0) {
                    maxVisible = 1;
                }

                //Margen al valor maximo de la grafica
                double upperBound = maxVisible * 1.1;
                yAxis.setAutoRanging(false);
                yAxis.setLowerBound(0);
                yAxis.setUpperBound(upperBound);

                //Calcular divisiones extra entre el valor maximo y 0
                double tickUnit = upperBound / 5;
                yAxis.setTickUnit(tickUnit);
                yAxis.setMinorTickVisible(true);
            });
            barOptionsContainer.getChildren().add(checkBar);
        }
        root.getChildren().add(barOptionsContainer);
    }

    //Devolver Pane
    public Pane getPane(){
        return root;
    }
}