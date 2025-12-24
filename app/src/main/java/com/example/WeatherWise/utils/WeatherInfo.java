package com.example.WeatherWise.utils;

import java.util.List;

public class WeatherInfo {
    private String temperature;
    private String humidity;
    private String weatherDescription;
    private String winddirection;
    private String windpower;
    private String city;
    private String Ultraviolet;
    private String aqi;
    private String pressure;
    private List<Integer> highTemps;
    private List<Integer> lowTemps;
    private List<String> days;
    private int feelslike;
    private String precip;
    private String vis;
    private String cloud;

    public WeatherInfo(String temperature, String humidity, String weatherDescription) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.weatherDescription = weatherDescription;
    }

    public WeatherInfo(String temperature, String humidity, String weatherDescription, String winddirection, String windpower, String city) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.weatherDescription = weatherDescription;
        this.winddirection = winddirection;
        this.windpower = windpower;
        this.city = city;
    }

    public int getFeelslike() {
        return feelslike;
    }

    public void setFeelslike(int feelslike) {
        this.feelslike = feelslike;
    }

    public String getPrecip() {
        return precip;
    }

    public void setPrecip(String precip) {
        this.precip = precip;
    }

    public String getVis() {
        return vis;
    }

    public void setVis(String vis) {
        this.vis = vis;
    }

    public String getCloud() {
        return cloud;
    }

    public void setCloud(String cloud) {
        this.cloud = cloud;
    }

    public List<String> getDays() {
        return days;
    }

    public void setDays(List<String> days) {
        this.days = days;
    }

    public List<Integer> getHighTemps() {
        return highTemps;
    }

    public void setHighTemps(List<Integer> highTemps) {
        this.highTemps = highTemps;
    }

    public List<Integer> getLowTemps() {
        return lowTemps;
    }

    public void setLowTemps(List<Integer> lowTemps) {
        this.lowTemps = lowTemps;
    }

    public String getPressure() {
        return pressure;
    }

    public void setPressure(String pressure) {
        this.pressure = pressure;
    }

    public String getAqi() {
        return aqi;
    }

    public void setAqi(String aqi) {
        this.aqi = aqi;
    }

    public String getUltraviolet() {
        return Ultraviolet;
    }

    public void setUltraviolet(String ultraviolet) {
        Ultraviolet = ultraviolet;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    public void setHumidity(String humidity) {
        this.humidity = humidity;
    }

    public void setWeatherDescription(String weatherDescription) {
        this.weatherDescription = weatherDescription;
    }

    public String getWinddirection() {
        return winddirection;
    }

    public void setWinddirection(String winddirection) {
        this.winddirection = winddirection;
    }

    public String getWindpower() {
        return windpower;
    }

    public void setWindpower(String windpower) {
        this.windpower = windpower;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getTemperature() {
        return temperature;
    }

    public String getHumidity() {
        return humidity;
    }

    public String getWeatherDescription() {
        return weatherDescription;
    }
}

