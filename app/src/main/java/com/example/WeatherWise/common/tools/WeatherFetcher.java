package com.example.WeatherWise.common.tools;

import android.util.Log;

import com.example.WeatherWise.common.api.SearchHttpSN;
import com.example.WeatherWise.utils.WeatherInfo;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class WeatherFetcher {

    public interface WeatherCallback {
        void onSuccess(WeatherInfo weatherInfo);

        void onFailure(String errorMessage);
    }

    public static void fetchWeatherByCityCode(String cityCode, WeatherCallback callback) {
        new Thread(() -> {
            try {
                SearchHttpSN.changeId(cityCode);
                // 假设 JSON 解析后映射到 WeatherInfo 对象
                WeatherInfo weatherInfo = parseWeatherJson(SearchHttpSN.getJson());
                callback.onSuccess(weatherInfo);
            } catch (Exception e) {
                e.printStackTrace();
                callback.onFailure(e.getMessage());
            }
        }).start();
    }

    private static WeatherInfo parseWeatherJson(String json) {
        WeatherInfo weatherInfo = null;
        try {
            JSONObject jsonObject = new JSONObject(json);
            // 获取 result 对象
            JSONObject result = jsonObject.getJSONObject("result");

            // 从 result 中获取 location 和 now 对象
            JSONObject location = result.getJSONObject("location");
            JSONObject now = result.getJSONObject("now");
            JSONArray forecasts = result.getJSONArray("forecasts");
            // 提取 location 和 now 的数据
            String country = location.getString("country");
            String province = location.getString("province");
            String city = location.getString("city");
            String name = location.getString("name");
            String id = location.getString("id");

            String weather = now.getString("text"); // 当前天气描述
            int temperature = now.getInt("temp"); // 当前温度
            int feelsLike = now.getInt("feels_like"); // 体感温度
            int humidity = now.getInt("rh"); // 湿度
            String aqi = "100";
            String windDirection = now.getString("wind_dir"); // 风向
            String windPower = now.getString("wind_class"); // 风力
            weatherInfo = new WeatherInfo(temperature + "°", humidity + "%", weather, windDirection, windPower, name);
            List<Integer> highTemps = new ArrayList<>();
            List<Integer> lowTemps = new ArrayList<>();
            List<String> days = new ArrayList<>();
            for (int i = 0; i < forecasts.length(); i++) {
                JSONObject forecast = forecasts.getJSONObject(i);
                int high = forecast.getInt("high");
                int low = forecast.getInt("low");
                String day = forecast.getString("week");
                highTemps.add(high);
                lowTemps.add(low);
                if (i == 0) day = "今天";
                else if (i == 1) day = "明天";
                days.add(day);
            }
            weatherInfo.setUltraviolet("最弱");
            weatherInfo.setAqi(aqi);
            weatherInfo.setPressure("1000");
            weatherInfo.setHighTemps(highTemps);
            weatherInfo.setLowTemps(lowTemps);
            weatherInfo.setFeelslike(feelsLike);
            weatherInfo.setPrecip("0.0mm");
            weatherInfo.setVis("17KM");
            weatherInfo.setCloud("91%");
            weatherInfo.setDays(days);
        } catch (JSONException e) {
            Log.e("Weather", "解析 JSON 出错：" + e.getMessage());
        }
        return weatherInfo;
    }
}

