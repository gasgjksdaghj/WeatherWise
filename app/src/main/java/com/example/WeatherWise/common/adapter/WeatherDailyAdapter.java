package com.example.WeatherWise.common.api.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.WeatherWise.R;
import com.example.WeatherWise.utils.WeatherDaily;
import com.example.WeatherWise.utils.WeatherUtil;

import java.util.List;

public class WeatherDailyAdapter extends RecyclerView.Adapter<WeatherDailyAdapter.ViewHolder> {

    private List<WeatherDaily> weatherDailyList;
    private OnItemClickListener onItemClickListener;

    public interface OnItemClickListener {
        void onItemClick(WeatherDaily item);
    }

    public WeatherDailyAdapter(List<WeatherDaily> weatherDailyList) {
        this.weatherDailyList = weatherDailyList;
    }



    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_weather_daily, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        WeatherDaily daily = weatherDailyList.get(position);
        holder.tvDate.setText(daily.getDate());
        WeatherUtil.changeIcon(holder.ivWeatherIcon, daily.getWeatherIcon());
        holder.tvTemperature.setText(daily.getTemperature());
        holder.itemView.setOnClickListener(v -> {
            if (onItemClickListener != null) onItemClickListener.onItemClick(daily);
        });
    }

    @Override
    public int getItemCount() {
        return weatherDailyList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvTemperature;
        ImageView ivWeatherIcon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvTemperature = itemView.findViewById(R.id.tv_temperature);
            ivWeatherIcon = itemView.findViewById(R.id.iv_weather_icon);
        }
    }
}

