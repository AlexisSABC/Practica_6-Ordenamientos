package logicPack;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class WeatherSystem {
    //Datos CSV
    private String[] weatherData;

    //Inicializar objeto
    public WeatherSystem(){
        //Cargar Datos
        loadAllData();
    }

    //Cargar todos los datos
    private void loadAllData(){
        String filePath = "src/main/java/weatherHistory.csv";
        ArrayList<String> weatherDataList = new ArrayList<>();

        //Cargar datos de arhivo
        try(BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = br.readLine()) != null){
                line = line.replace(" ", "\n");
                weatherDataList.add(line);
            }

        }catch(IOException e){
            e.printStackTrace();
        }

        //Pasar de ArrayList a Arreglo
        weatherData = weatherDataList.toArray(new String[0]);
    }

    //Devolver arreglo de elementos
    public String[] getWeatherData(){
        return weatherData;
    }

    //Ordenar por Quick Sort
    public long sortByQuick(){
        long start = System.nanoTime();
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Merge Sort
    public long sortByMerge(){
        long start = System.nanoTime();
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Shell Sort
    public long sortByShell(){
        long start = System.nanoTime();
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Seleccion Directa
    public long sortBySelection(){
        long start = System.nanoTime();
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Radix Sort
    public long sortByRadix(){
        long start = System.nanoTime();
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Sort de Arrays
    public long sortBySort(){
        long start = System.nanoTime();
        long end = System.nanoTime();

        return end - start;
    }

    //Ordenar por Parallel Sort de Arrays
    public long sortByParallel(){
        long start = System.nanoTime();
        long end = System.nanoTime();

        return end - start;
    }
}