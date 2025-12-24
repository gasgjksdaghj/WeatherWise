package com.example.WeatherWise.common.api.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.WeatherWise.R;
import com.example.WeatherWise.common.tools.CSVParser;
import com.example.WeatherWise.common.tools.WeatherFetcher;
import com.example.WeatherWise.utils.CityWeather;
import com.example.WeatherWise.utils.WeatherInfo;

import java.util.ArrayList;
import java.util.List;

import lecho.lib.hellocharts.model.Axis;
import lecho.lib.hellocharts.model.AxisValue;
import lecho.lib.hellocharts.model.Line;
import lecho.lib.hellocharts.model.LineChartData;
import lecho.lib.hellocharts.model.PointValue;
import lecho.lib.hellocharts.view.LineChartView;

public class WeatherChartAdapter extends RecyclerView.Adapter<WeatherChartAdapter.ViewHolder> {
    private List<CityWeather> cityWeatherList;
    private final Context context;
    WeatherInfo weatherInfo;

    public WeatherChartAdapter(Context context, List<CityWeather> cityWeatherList) {
        this.context = context;
        this.cityWeatherList = cityWeatherList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_weather_chart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        CityWeather cityWeather = cityWeatherList.get(position);
        holder.cityName.setText(cityWeather.getCityName());
        String cityName = cityWeather.getCityName();
        CSVParser csvParser = new CSVParser(context);
        String cityCode = csvParser.getDistrictCode(cityName);
        // 异步获取天气信息
        WeatherFetcher.fetchWeatherByCityCode(cityCode, new WeatherFetcher.WeatherCallback() {
            @Override
            public void onSuccess(WeatherInfo weatherInfo) {
                // 更新 UI
                holder.tvtemperature.post(() -> {
                    holder.tvtemperature.setText(weatherInfo.getTemperature());
                    holder.tvWeather.setText(weatherInfo.getWeatherDescription());
                    holder.tvwind.setText(weatherInfo.getWinddirection() + weatherInfo.getWindpower());
                    holder.tvhumidity.setText(weatherInfo.getHumidity());
                    holder.tvuvIndex.setText(weatherInfo.getUltraviolet());

                    int aqi = Integer.parseInt(weatherInfo.getAqi());
                    String Aqi = "AQI ";
                    if (aqi <= 50) Aqi += "优";
                    else if (aqi <= 100) Aqi += "良";
                    else if (aqi <= 150) Aqi += "轻度污染";
                    else if (aqi <= 200) Aqi += "中度污染";
                    else if (aqi <= 250) Aqi += "重度污染";
                    else Aqi += "严重污染";
                    holder.tvaqi.setText(Aqi);

                    holder.tvpressure.setText(weatherInfo.getPressure() + "hPa");



                    drawChart(holder.chartView, weatherInfo.getHighTemps(), weatherInfo.getLowTemps(), weatherInfo.getDays());
                });
            }

            @Override
            public void onFailure(String errorMessage) {
                holder.tvtemperature.post(() -> {
                    holder.tvtemperature.setText("加载失败");
                });
            }
        });
    }

    @Override
    public int getItemCount() {
        return cityWeatherList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView cityName;
        LineChartView chartView;
        TextView tvtemperature;
        TextView tvWeather;
        TextView tvwind;
        TextView tvhumidity;
        ImageView ivweather;
        TextView tvuvIndex;
        TextView tvaqi;
        TextView tvpressure;


        public ViewHolder(View itemView) {
            super(itemView);
            cityName = itemView.findViewById(R.id.tv_city);
            chartView = itemView.findViewById(R.id.chartView);
            tvtemperature = itemView.findViewById(R.id.tv_temperature);
            tvWeather = itemView.findViewById(R.id.tv_weather_state_tv);
            tvwind = itemView.findViewById(R.id.tv_wind_info);
            tvhumidity = itemView.findViewById(R.id.tv_humidity);
            ivweather = itemView.findViewById(R.id.iv_weather);
            tvuvIndex = itemView.findViewById(R.id.tv_uvIndex);
            tvaqi = itemView.findViewById(R.id.tv_air);
            tvpressure = itemView.findViewById(R.id.tv_pressure);


        }
    }

    private void drawChart(LineChartView chartView, List<Integer> highTemps, List<Integer> lowTemps, List<String> days) {
        // 温度列表导入
        List<PointValue> highPoints = new ArrayList<>();
        List<PointValue> lowPoints = new ArrayList<>();
        List<AxisValue> xAxisValues = new ArrayList<>();
        // 将温度数据转换为图表的点
        for (int i = 0; i < highTemps.size(); i++) {
            highPoints.add(new PointValue(i, highTemps.get(i)));
            lowPoints.add(new PointValue(i, lowTemps.get(i)));
            xAxisValues.add(new AxisValue(i).setLabel(days.get(i)));
        }

        // 将温度数据转换为图表的点
        Line highLine = new Line(highPoints).setColor(Color.RED).setCubic(false).setHasLabels(true).setStrokeWidth(1) ;
        Line lowLine = new Line(lowPoints).setColor(Color.BLUE).setCubic(false).setHasLabels(true).setStrokeWidth(1) ;

        // 将折线加入到图表中
        List<Line> lines = new ArrayList<>();
        lines.add(highLine);// 添加高温折线
        lines.add(lowLine);// 添加低温折线

        // Prepare chart data
        LineChartData data = new LineChartData();
        data.setLines(lines);// 设置图表的数据（包括高温和低温折线）

        // Configure chart axes
        Axis xAxis = new Axis(xAxisValues).setName("日期").setTextColor(Color.BLACK).setHasLines(true);
        Axis yAxis = new Axis().setName("温度").setTextColor(Color.BLACK).setHasLines(true);
        chartView.setBackgroundColor(Color.parseColor("#E9EBFE"));  // 设置图表背景颜色

        chartView.setInteractive(true);  // 启用图表的交互效果
        chartView.setZoomEnabled(true);  // 启用缩放功能
        chartView.setScrollEnabled(true);  // 启用滑动功能



        data.setAxisXBottom(xAxis);// 设置X轴
        data.setAxisYLeft(yAxis);// 设置Y轴

        // Set data to chart
        chartView.setLineChartData(data);// 将数据绑定到 LineChartView 上

    }
}