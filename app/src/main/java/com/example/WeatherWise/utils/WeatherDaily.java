package com.example.WeatherWise.utils;

public class WeatherDaily {
    private String date;
    private String weather;
    private String temperature;
    private String wc_day;
    private String wd_day;
    private String wc_night;
    private String wd_night;
    private String weather_night;

    public WeatherDaily(String date, String weather, String temperature) {
        this.date = date;
        this.weather = weather;
        this.temperature = temperature;
    }

    public WeatherDaily(String date, String weather, String temperature, String wc_day, String wd_day, String wc_night, String wd_night, String weather_night) {
        this.date = date;
        this.weather = weather;
        this.temperature = temperature;
        this.wc_day = wc_day;
        this.wd_day = wd_day;
        this.wc_night = wc_night;
        this.wd_night = wd_night;
        this.weather_night = weather_night;
    }

    public String getDate() {
        return date;
    }

    public String getWeatherIcon() {
        return weather;
    }

    public String getTemperature() {
        return temperature;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    public String getWc_day() {
        return wc_day;
    }

    public void setWc_day(String wc_day) {
        this.wc_day = wc_day;
    }

    public String getWd_day() {
        return wd_day;
    }

    public void setWd_day(String wd_day) {
        this.wd_day = wd_day;
    }

    public String getWc_night() {
        return wc_night;
    }

    public void setWc_night(String wc_night) {
        this.wc_night = wc_night;
    }

    public String getWd_night() {
        return wd_night;
    }

    public void setWd_night(String wd_night) {
        this.wd_night = wd_night;
    }

    public String getWeather_night() {
        return weather_night;
    }

    public void setWeather_night(String weather_night) {
        this.weather_night = weather_night;
    }
}

