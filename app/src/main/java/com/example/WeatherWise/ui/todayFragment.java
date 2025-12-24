package com.example.WeatherWise.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.example.WeatherWise.R;
import com.example.WeatherWise.adapter.WeatherDailyAdapter;
import com.example.WeatherWise.api.SearchHttpSN;
import com.example.WeatherWise.utils.WeatherDaily;
import com.example.WeatherWise.utils.WeatherInfo;
import com.example.WeatherWise.utils.WeatherUtil;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link todayFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class todayFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private SharedPreferences sharedPreferences;
    private AMapLocationClient locationClient;
    private TextView tvCity, tvWeather;
    private TextView tvtemperature;
    private TextView tvwind;
    private TextView tvhumidity;
    private ImageView ivweather;
    private TextView tvuvIndex;
    private TextView tvaqi;
    private TextView tvpressure;

    private RecyclerView rvdaily;
    List<WeatherDaily> weatherDailyList;
    private static WeatherInfo weatherInfo1 = null;

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public todayFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment todayFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static todayFragment newInstance(String param1, String param2) {
        todayFragment fragment = new todayFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_today, container, false);
        // Inflate the layout for this fragment
        tvCity = view.findViewById(R.id.tv_city);
        tvWeather = view.findViewById(R.id.tv_weather_state_tv);
        tvtemperature = view.findViewById(R.id.tv_temperature);
        tvwind = view.findViewById(R.id.tv_wind_info);
        tvhumidity = view.findViewById(R.id.tv_humidity);
        ivweather = view.findViewById(R.id.iv_weather);
        tvuvIndex = view.findViewById(R.id.tv_uvIndex);
        tvaqi = view.findViewById(R.id.tv_air);
        tvpressure = view.findViewById(R.id.tv_pressure);



        rvdaily = view.findViewById(R.id.rv_seven_day_daily);
        rvdaily.setLayoutManager(new LinearLayoutManager(getContext()));
        // 初始化高德地图定位
        try {
            initLocation();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return view;
    }

    private void initLocation() throws Exception {
        // 创建定位客户端
        locationClient = new AMapLocationClient(requireContext());

        // 配置定位参数
        AMapLocationClientOption locationOption = new AMapLocationClientOption();
        locationOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        locationOption.setOnceLocation(true);

        // 设置定位参数
        locationClient.setLocationOption(locationOption);

        // 设置定位监听
        locationClient.setLocationListener(new AMapLocationListener() {
            @Override
            public void onLocationChanged(AMapLocation location) {
                if (location != null && location.getErrorCode() == 0) {
                    // 获取定位城市
                    String city = location.getCity();
                    String cityAdCode = location.getAdCode();
                    city = "杭州市";
                    cityAdCode = "330100";
                    Log.d("TAG", city);
                    // 获取天气数据
                    fetchWeatherData(cityAdCode);
                } else {
                    tvCity.setText("定位失败");
                    tvWeather.setText("请检查网络或定位权限");
                }
            }
        });
        // 开始定位
        locationClient.startLocation();
    }

    private void fetchWeatherData(String cityAdCode) {
        new Thread(() -> {
            try {
                // 获取响应码
                sharedPreferences = getActivity().getSharedPreferences("UserSettings", Context.MODE_PRIVATE);
                String AdCode = sharedPreferences.getString("districtId", cityAdCode);
                SearchHttpSN.changeId(AdCode);
                String json = SearchHttpSN.getJson();
                JSONObject jsonResponse = new JSONObject(json);
                if (jsonResponse.getInt("status") == 0) parseWeatherJson(json);
                else System.out.println("API调用失败: " + jsonResponse.getString("message"));
                // 关闭连接
            } catch (Exception e) {
                Log.e("Weather", "请求失败：" + e.getMessage());
            }
        }).start();
    }

    // 解析 JSON 数据
    private String parseWeatherJson(String json) {
        try {
            JSONObject jsonObject = new JSONObject(json);
            // 获取 result 对象
            JSONObject result = jsonObject.getJSONObject("result");

            // 从 result 中获取 location 和 now 对象
            JSONObject location = result.getJSONObject("location");
            JSONObject now = result.getJSONObject("now");
//            JSONArray indexes = result.getJSONArray("indexes");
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
//            String aqi = now.getString("sqi");
            String aqi = "100";
            String windDirection = now.getString("wind_dir"); // 风向
            String windPower = now.getString("wind_class"); // 风力
            WeatherInfo weatherInfo = new WeatherInfo(temperature + "°", humidity + "%", weather, windDirection, windPower, name);

            weatherInfo.setUltraviolet("最弱");
            weatherInfo.setAqi(aqi);
            weatherInfo.setPressure("1000");


            weatherDailyList = new ArrayList<>();
            for (int i = 0; i < forecasts.length(); i++) {
                JSONObject forecast = forecasts.getJSONObject(i);
                String weather_day = forecast.getString("text_day");
                String weather_night = forecast.getString("text_night");
                int high = forecast.getInt("high");
                int low = forecast.getInt("low");
                String wc_day = forecast.getString("wc_day");
                String wd_day = forecast.getString("wd_day");
                String wc_night = forecast.getString("wc_night");
                String wd_night = forecast.getString("wd_night");
                String date = forecast.getString("date");
                String week = forecast.getString("week");

                int index = date.indexOf("-");
                int index2 = date.indexOf("-", index + 1);
                String month = date.substring(index + 1, index2);
                String day = date.substring(index2 + 1);

                if (i == 0) week = "今天";
                else if (i == 1) week = "明天";

                weatherDailyList.add(new WeatherDaily(month + "月" + day + "日 " + week, weather_day, high + "℃ / " + low + "℃", wc_day, wd_day, wc_night, wd_night, weather_night));
            }
            updateUI(weatherInfo);
            return weather + " " + temperature + "℃";

        } catch (JSONException e) {
            Log.e("Weather", "解析 JSON 出错：" + e.getMessage());
        }
        return "天气信息获取失败";
    }


    // 更新 UI（需要在主线程中）
    private void updateUI(WeatherInfo weatherInfo) {
        requireActivity().runOnUiThread(() -> {
            tvCity.setText(weatherInfo.getCity());
            tvtemperature.setText(weatherInfo.getTemperature());
            tvWeather.setText(weatherInfo.getWeatherDescription());
            tvwind.setText(weatherInfo.getWinddirection() + weatherInfo.getWindpower());
            tvhumidity.setText(weatherInfo.getHumidity());
            WeatherUtil.changeIcon(ivweather, weatherInfo.getWeatherDescription());
            tvuvIndex.setText(weatherInfo.getUltraviolet());
            int aqi = Integer.parseInt(weatherInfo.getAqi());
            String Aqi = "AQI ";
            if (aqi <= 50) Aqi += "优";
            else if (aqi <= 100) Aqi += "良";
            else if (aqi <= 150) Aqi += "轻度污染";
            else if (aqi <= 200) Aqi += "中度污染";
            else if (aqi <= 250) Aqi += "重度污染";
            else Aqi += "严重污染";
            tvaqi.setText(Aqi);
            tvpressure.setText(weatherInfo.getPressure() + "hPa");
            WeatherDailyAdapter adapter1 = new WeatherDailyAdapter(weatherDailyList);
            rvdaily.setAdapter(adapter1);

        });
    }



    @Override
    public void onDestroy() {
        super.onDestroy();
        if (locationClient != null) locationClient.onDestroy();
    }
}