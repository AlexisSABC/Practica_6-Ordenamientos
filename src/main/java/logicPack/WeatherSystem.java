package logicPack;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class WeatherSystem {
    //Datos CSV
    private String[] weatherData;

    //Tiempos de ordenamiento
    private long[] sortTimes;

    //Datos dobles separados
    private double[] temperatureData;
    private double[] appTemperatureData;
    private double[] humidityData;
    private double[] windSpeedData;
    private double[] windBearingData;
    private double[] visibilityData;
    private double[] loudCoverData;
    private double[] pressureData;

    //Inicializar objeto
    public WeatherSystem(){
        //Cargar Datos
        loadAllData();

        //Inicializar arreglos
        int dataLength = weatherData.length - 1;
        sortTimes = new long[7];
        temperatureData = new double[dataLength];
        appTemperatureData = new double[dataLength];
        humidityData = new double[dataLength];
        windSpeedData = new double[dataLength];
        windBearingData = new double[dataLength];
        visibilityData = new double[dataLength];
        loudCoverData = new double[dataLength];
        pressureData = new double[dataLength];

        //Separar datos en arreglos
        splitNumericData();
    }

    //Cargar todos los datos
    private void loadAllData(){
        String filePath = "src/main/java/weatherHistory.csv";
        ArrayList<String> weatherDataList = new ArrayList<>();

        //Cargar datos de arhivo
        try(BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = br.readLine()) != null){
                weatherDataList.add(line);
            }

        }catch(IOException e){
            e.printStackTrace();
        }

        //Pasar de ArrayList a Arreglo
        weatherData = weatherDataList.toArray(new String[0]);
    }

    //Separar datos numericos
    private void splitNumericData(){
        for(int i = 1; i < weatherData.length; i++){
            String[] lineData = weatherData[i].split(",");

            temperatureData[i - 1] = Double.parseDouble(lineData[3]);
            appTemperatureData[i - 1] = Double.parseDouble(lineData[4]);
            humidityData[i - 1] = Double.parseDouble(lineData[5]);
            windSpeedData[i - 1] = Double.parseDouble(lineData[6]);
            windBearingData[i - 1] = Double.parseDouble(lineData[7]);
            visibilityData[i - 1] = Double.parseDouble(lineData[8]);
            loudCoverData[i - 1] = Double.parseDouble(lineData[9]);
            pressureData[i - 1] = Double.parseDouble(lineData[10]);
        }
    }

    //Devolver arreglo de elementos
    public String[] getWeatherData(){
        return weatherData;
    }

    //Ordenar por Quick Sort
    private long sortByQuick(double[] data){
        long start = System.nanoTime();
        QuickSort sort = new QuickSort(data);
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Merge Sort
    private long sortByMerge(double[] data){
        long start = System.nanoTime();
        MergeSort sort = new MergeSort(data);
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Shell Sort
    private long sortByShell(double[] data){
        long start = System.nanoTime();
        ShellSort sort = new ShellSort(data);
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Seleccion Directa
    private long sortBySelection(double[] data){
        long start = System.nanoTime();
        SelectionSort sort = new SelectionSort(data);
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Radix Sort
    private long sortByRadix(double[] data){
        long start = System.nanoTime();
        RadixSortFloats sort = new RadixSortFloats(data);
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Sort de Arrays
    private long sortBySort(double[] data){
        long start = System.nanoTime();
        Arrays.sort(data);
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Parallel Sort de Arrays
    private long sortByParallel(double[] data){
        long start = System.nanoTime();
        Arrays.parallelSort(data);
        long end = System.nanoTime();

        return end - start;
    }

    //Determinar que dato ordenar
    public void sortData(int dataID){
        //Determinar dato a ordenar
        double[] data = null;
        switch(dataID){
            case 1:
                data = temperatureData.clone();
                break;

            case 2:
                data = appTemperatureData.clone();
                break;

            case 3:
                data = humidityData.clone();
                break;

            case 4:
                data = windSpeedData.clone();
                break;

            case 5:
                data = windBearingData.clone();
                break;

            case 6:
                data = visibilityData.clone();
                break;

            case 7:
                data = loudCoverData.clone();
                break;

            case 8:
                data = pressureData.clone();
                break;

            default:
                //Hacer nada
                break;
        }

        //Realizar y guardar tiempos de ordenamiento
        sortTimes[0] = sortByQuick(data.clone());
        sortTimes[1] = sortByMerge(data.clone());
        sortTimes[2] = sortByShell(data.clone());
        sortTimes[3] = sortBySelection(data.clone());
        sortTimes[4] = sortByRadix(data.clone());
        sortTimes[5] = sortBySort(data.clone());
        sortTimes[6] = sortByParallel(data.clone());

        /**sortTimes[0] = 10;
        sortTimes[1] = 10;
        sortTimes[2] = 10;
        sortTimes[3] = 10;
        sortTimes[4] = 10;
        sortTimes[5] = 10;
        sortTimes[6] = 10;*/
    }

    //Devolver arreglo de tiempoes
    public long[] getSortTimes(){
        return sortTimes;
    }
}