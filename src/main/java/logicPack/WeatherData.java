package logicPack;

import javafx.beans.property.SimpleStringProperty;

public class WeatherData {
    //Datos de clima
    private final SimpleStringProperty formattedDate;
    private final SimpleStringProperty summary;
    private final SimpleStringProperty precipType;
    private final SimpleStringProperty temperature;
    private final SimpleStringProperty apparentTemperature;
    private final SimpleStringProperty humidity;
    private final SimpleStringProperty windSpeed;
    private final SimpleStringProperty windBearing ;
    private final SimpleStringProperty visibility;
    private final SimpleStringProperty cloudCover;
    private final SimpleStringProperty pressure;
    private final SimpleStringProperty dailySummary;

    //Construir objeto
    public WeatherData(String formattedDate, String summary, String precipType, String temperature, String apparentTemperature, String humidity, String windSpeed, String windBearing, String visibility, String cloudCover, String pressure, String dailySummary){
        this.formattedDate = new SimpleStringProperty(formattedDate);
        this.summary = new SimpleStringProperty(summary);
        this.precipType = new SimpleStringProperty(precipType);
        this.temperature = new SimpleStringProperty(temperature);
        this.apparentTemperature = new SimpleStringProperty(apparentTemperature);
        this.humidity = new SimpleStringProperty(humidity);
        this.windSpeed = new SimpleStringProperty(windSpeed);
        this.windBearing = new SimpleStringProperty(windBearing);
        this.visibility = new SimpleStringProperty(visibility);
        this.cloudCover = new SimpleStringProperty(cloudCover);
        this.pressure = new SimpleStringProperty(pressure);
        this.dailySummary = new SimpleStringProperty(dailySummary);
    }

    //Getters
    public String getFormattedDate(){return formattedDate.get();};
    public String getSummary(){return summary.get();};
    public String getPrecipType(){return precipType.get();};
    public String getTemperature(){return temperature.get();};
    public String getApparentTemperature(){return apparentTemperature.get();};
    public String getHumidity(){return humidity.get();};
    public String getWindSpeed(){return windSpeed.get();};
    public String getWindBearing(){return windBearing.get();};
    public String getVisibility(){return visibility.get();};
    public String getCloudCover(){return cloudCover.get();};
    public String getPressure(){return pressure.get();};
    public String getDailySummary(){return dailySummary.get();};
}