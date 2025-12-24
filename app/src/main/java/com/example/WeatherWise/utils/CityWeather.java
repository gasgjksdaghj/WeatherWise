package com.example.WeatherWise.utils;

import java.util.List;

public class CityWeather {
    private String cityName; // 城市名称
    private List<Integer> highTemps; // 每天的最高温度
    private List<Integer> lowTemps; // 每天的最低温度

    public CityWeather(String cityName, List<Integer> highTemps, List<Integer> lowTemps) {
        this.cityName = cityName;
        this.highTemps = highTemps;
        this.lowTemps = lowTemps;
    }

    public String getCityName() {
        return cityName;
    }

    public List<Integer> getHighTemps() {
        return highTemps;
    }

    public List<Integer> getLowTemps() {
        return lowTemps;
    }
}


