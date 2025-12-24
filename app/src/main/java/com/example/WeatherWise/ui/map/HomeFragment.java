package com.example.WeatherWise.ui.map;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.MyLocationConfiguration;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.model.LatLng;
import com.example.WeatherWise.R;
import com.example.WeatherWise.databinding.FragmentHomeBinding;
import com.example.WeatherWise.common.tools.CSVParser;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private MapView mMapView = null;
    private BaiduMap mBaiduMap;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        HomeViewModel homeViewModel =
                new ViewModelProvider(this).get(HomeViewModel.class);

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        Log.d("TAG", "onViewCreated: ");
        // 初始化 MapView
        mMapView = view.findViewById(R.id.baiduMapView);
        mBaiduMap = mMapView.getMap();

        // 设置地图放大的倍数
        init();

        // 指定的固定经纬度（杭州师范大学仓前校区）
        LatLng hangzhouNormalUniversity = new LatLng(30.2996, 120.0207); // 杭州师范大学仓前校区

        // 设置地图的中心点
        MapStatus.Builder builder = new MapStatus.Builder();
        builder.target(hangzhouNormalUniversity).zoom(18.0f);  // 你可以根据需要调整缩放级别
        mBaiduMap.setMapStatus(MapStatusUpdateFactory.newMapStatus(builder.build()));

        super.onViewCreated(view, savedInstanceState);
    }

    /**
     * 设置地图放大的倍数
     */
    public void init() {
        Log.d("TAG", "init: 进入init");
        // 设置地图放大的倍数
        MapStatus.Builder builder = new MapStatus.Builder();
        builder.zoom(18f);
        mBaiduMap.setMapStatus(MapStatusUpdateFactory.newMapStatus(builder.build()));
    }

    @Override
    public void onPause() {
        super.onPause();
        mMapView.onPause();
    }

    @Override
    public void onResume() {
        super.onResume();
        mMapView.onResume();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void onDestroy() {
        mMapView.onDestroy();
        mMapView = null;
        super.onDestroy();
    }
}

