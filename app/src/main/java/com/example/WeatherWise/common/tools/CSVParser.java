package com.example.WeatherWise.common.tools;

import android.content.Context;

import com.baidu.mapapi.model.LatLng;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class CSVParser {

    private final Map<String, String> districtToCodeMap = new HashMap<>();
    private final Map<String, LatLng> cityCoordinatesMap = new HashMap<>();

    public CSVParser(Context context) {
        loadCSV(context);
    }

    private void loadCSV(Context context) {
        try {
            // 打开 assets 文件夹中的 CSV 文件
            InputStream inputStream = context.getAssets().open("city_data.csv");
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            String line;

            // 跳过标题行
            reader.readLine();

            // 逐行读取 CSV 内容
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(","); // 用逗号分割每一行
                if (parts.length > 5) {
                    String district = parts[5];        // 获取 district 列
                    String districtCode = parts[1];   // 获取 districtcode 列
                    districtToCodeMap.put(district, districtCode); // 建立映射
                    double lon = Double.parseDouble(parts[6]);
                    double lat = Double.parseDouble(parts[7]);
                    cityCoordinatesMap.put(districtCode, new LatLng(lon, lat));
                }
            }

            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 根据 district 获取 districtcode
    public String getDistrictCode(String district) {
        return districtToCodeMap.get(district);
    }

    public LatLng getCityCoordinatesMap(String districtCode) {
        return cityCoordinatesMap.get(districtCode);
    }
}
