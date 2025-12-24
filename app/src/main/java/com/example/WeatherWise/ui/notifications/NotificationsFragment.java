package com.example.WeatherWise.ui.notifications;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import com.example.WeatherWise.R;
import com.example.WeatherWise.SQLite.WeatherDatabaseHelper;
import com.example.WeatherWise.adapter.WeatherChartAdapter;
import com.example.WeatherWise.databinding.FragmentNotificationsBinding;
import com.example.WeatherWise.utils.CityWeather;

import java.util.Arrays;
import java.util.List;

public class NotificationsFragment extends Fragment {

    private FragmentNotificationsBinding binding;
    private WeatherDatabaseHelper dbHelper;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        NotificationsViewModel notificationsViewModel =
                new ViewModelProvider(this).get(NotificationsViewModel.class);

        binding = FragmentNotificationsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        LinearLayout indicatorLayout = view.findViewById(R.id.indicatorLayout);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        dbHelper = new WeatherDatabaseHelper(getContext());
        if (dbHelper.getAllWeather().isEmpty()) initSampleData();

        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("UserSettings", Context.MODE_PRIVATE);
        int limit = Math.min(sharedPreferences.getInt("historyLimit", 10), dbHelper.getAllWeather().size());
        List<CityWeather> cityWeatherList = dbHelper.getLatestWeather(limit);

        WeatherChartAdapter adapter = new WeatherChartAdapter(getContext(), cityWeatherList);
        recyclerView.setAdapter(adapter);

        // 创建点指示器
        for (int i = 0; i < cityWeatherList.size(); i++) {
            View dot = new View(getContext());
            dot.setBackgroundResource(R.drawable.indicator_dot_inactive);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(16, 16);
            params.setMargins(8, 0, 8, 0);
            dot.setLayoutParams(params);
            indicatorLayout.addView(dot);
        }

        // 设置第一个点为选中状态
        if (indicatorLayout.getChildCount() > 0)
            indicatorLayout.getChildAt(0).setBackgroundResource(R.drawable.indicator_dot_active);

        // 添加分页效果
        PagerSnapHelper snapHelper = new PagerSnapHelper();
        snapHelper.attachToRecyclerView(recyclerView);

        // 添加滑动监听
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    int currentPosition = ((LinearLayoutManager) recyclerView.getLayoutManager())
                            .findFirstCompletelyVisibleItemPosition();
                    if (currentPosition != RecyclerView.NO_POSITION) {
                        CityWeather currentCityWeather = cityWeatherList.get(currentPosition);
                        System.out.println("当前城市：" + currentCityWeather.getCityName());
                    }
                    // 更新指示器状态
                    for (int i = 0; i < indicatorLayout.getChildCount(); i++) {
                        View dot = indicatorLayout.getChildAt(i);
                        if (i == currentPosition)
                            dot.setBackgroundResource(R.drawable.indicator_dot_active);
                        else dot.setBackgroundResource(R.drawable.indicator_dot_inactive);
                    }
                }
            }
        });
    }

    private void initSampleData() {
        dbHelper.insertWeather("杭州", Arrays.asList(15, 16, 17, 18, 20), Arrays.asList(10, 11, 12, 13, 15));
        dbHelper.insertWeather("南京", Arrays.asList(14, 15, 16, 17, 18), Arrays.asList(8, 9, 10, 11, 12));
        dbHelper.insertWeather("上海", Arrays.asList(20, 21, 22, 23, 24), Arrays.asList(15, 16, 17, 18, 19));
    }
}