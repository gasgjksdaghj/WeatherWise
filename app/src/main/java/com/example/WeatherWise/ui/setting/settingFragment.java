package com.example.WeatherWise.ui.setting;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.WeatherWise.R;
import com.example.WeatherWise.common.SQLite.WeatherDatabaseHelper;
import com.example.WeatherWise.common.api.SearchHttpSN;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class settingFragment extends Fragment {

    private SettingViewModel mViewModel;

    private static final int REQUEST_PICK_IMAGE = 1;
    private SharedPreferences sharedPreferences;
    private ImageView ivUserAvatar;
    private Spinner spinnerDefaultCity;
    private EditText etPassword, etHistoryLimit;
    private Switch switchAutoLogin;

    private Spinner spnProvince, spnCity, spnDistrict;
    private Button btnSetCity;

    private Map<String, List<String>> provinceCityMap = new HashMap<>();
    private Map<String, List<String>> cityDistrictMap = new HashMap<>();
    private Map<String, String> districtIdMap = new HashMap<>();

    private String selectedProvince, selectedCity, selectedDistrict;


    public static settingFragment newInstance() {
        return new settingFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_setting, container, false);


        // 初始化控件
        ivUserAvatar = view.findViewById(R.id.ivUserAvatar);
        etPassword = view.findViewById(R.id.etPassword);
        etHistoryLimit = view.findViewById(R.id.etHistoryLimit);
        switchAutoLogin = view.findViewById(R.id.switchAutoLogin);
        Button btnChangeAvatar = view.findViewById(R.id.btnChangeAvatar);
        Button btnChangePassword = view.findViewById(R.id.btnChangePassword);
        Button btnAddCity = view.findViewById(R.id.btnAddCity);
        Button btnSaveHistoryLimit = view.findViewById(R.id.btnSaveHistoryLimit);
        // 加载 SharedPreferences
        sharedPreferences = getActivity().getSharedPreferences("UserSettings", Context.MODE_PRIVATE);

        // 设置控件默认值
        switchAutoLogin.setChecked(sharedPreferences.getBoolean("autoLogin", false));
        etHistoryLimit.setText(String.valueOf(sharedPreferences.getInt("historyLimit", 10)));

        spnProvince = view.findViewById(R.id.spn);
        spnCity = view.findViewById(R.id.city);
        spnDistrict = view.findViewById(R.id.counstryside);
        btnSetCity = view.findViewById(R.id.setcity);

        setupData();
        setupSpinners();

        // 设置默认城市
        btnSetCity.setOnClickListener(v -> {
            if (selectedDistrict != null) {
                String districtId = districtIdMap.get(selectedDistrict);
                SearchHttpSN.changeId(districtId);
                sharedPreferences.edit().putString("districtId", districtId).apply();
            }
        });
        // 添加感兴趣城市
        btnAddCity.setOnClickListener(v -> {
            if (selectedDistrict != null) {
                String districtId = districtIdMap.get(selectedDistrict);
                Log.d("TAG", "onCreateView: " + selectedDistrict);
                new Thread(() -> {
                    try {
                        SearchHttpSN.changeId(districtId);
                        String json = SearchHttpSN.getJson();
                        JSONObject jsonResponse = new JSONObject(json);
                        if (jsonResponse.getInt("status") == 0) {
                            Log.d("TAG", "onCreateView: 正在读取JSON");
                            parseWeatherJson(json, selectedDistrict);
                        } else
                            Log.d("TAG", "onCreateView: 获取JSON失败");
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }).start();
            }
        });
        // 修改头像
        btnChangeAvatar.setOnClickListener(v -> openImagePicker());

        // 修改密码
        btnChangePassword.setOnClickListener(v -> {
            String password = etPassword.getText().toString();
            sharedPreferences.edit().putString("password", password).apply();
            // 读取assets中的user.txt文件并修改密码
            String[] updatedCredentials = updatePasswordInFile(password);

            if (updatedCredentials != null) {
                // 保存修改后的用户名和密码到 SharedPreferences
                sharedPreferences.edit().putString("password", password).apply();

                // 提示用户修改成功
                Toast.makeText(getContext(), "密码已保存", Toast.LENGTH_SHORT).show();
            } else Toast.makeText(getContext(), "密码修改失败", Toast.LENGTH_SHORT).show();
            Toast.makeText(getContext(), "密码已保存", Toast.LENGTH_SHORT).show();
        });



        // 设置历史记录限制
        btnSaveHistoryLimit.setOnClickListener(v -> {
            int limit = Integer.parseInt(etHistoryLimit.getText().toString());
            if (limit < 1 || limit > 10) {
                Toast.makeText(getContext(), "请输入 1 到 10 之间的数字", Toast.LENGTH_SHORT).show();
                return;
            }
            sharedPreferences.edit().putInt("historyLimit", limit).apply();
            Toast.makeText(getContext(), "历史记录设置已保存", Toast.LENGTH_SHORT).show();
        });

        // 自动登录开关
        switchAutoLogin.setOnCheckedChangeListener((buttonView, isChecked) -> {
            sharedPreferences.edit().putBoolean("autoLogin", isChecked).apply();
            Toast.makeText(getContext(), "自动登录设置已保存", Toast.LENGTH_SHORT).show();
        });

        return view;
    }

    private void parseWeatherJson(String json, String selectedDistrict) {
        try {
            Log.d("TAG", "parseWeatherJson: 读取JSon");
            JSONObject jsonObject = new JSONObject(json);
            JSONObject result = jsonObject.getJSONObject("result");
            JSONArray forecasts = result.getJSONArray("forecasts");
            List<Integer> highTemps = new ArrayList<>();
            List<Integer> lowTemps = new ArrayList<>();
            for (int i = 0; i < forecasts.length(); i++) {
                JSONObject forecast = forecasts.getJSONObject(i);
                int high = forecast.getInt("high");
                int low = forecast.getInt("low");
                highTemps.add(high);
                lowTemps.add(low);
            }
            Log.d("TAG", "parseWeatherJson: 添加成功" + highTemps.toString());
            WeatherDatabaseHelper dbHelper = new WeatherDatabaseHelper(getContext());
            dbHelper.insertWeather(selectedDistrict, highTemps, lowTemps);
        } catch (JSONException e) {
            Log.e("Weather", "解析 JSON 出错：" + e.getMessage());
        }
    }

    private void setupSpinners() {
        ArrayAdapter<String> provinceAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, new ArrayList<>(provinceCityMap.keySet()));
        provinceAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnProvince.setAdapter(provinceAdapter);

        spnProvince.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedProvince = (String) parent.getItemAtPosition(position);
                updateCitySpinner(selectedProvince);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        spnCity.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCity = (String) parent.getItemAtPosition(position);
                updateDistrictSpinner(selectedCity);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        spnDistrict.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedDistrict = (String) parent.getItemAtPosition(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void updateCitySpinner(String province) {
        List<String> cities = provinceCityMap.get(province);
        ArrayAdapter<String> cityAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, cities);
        cityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnCity.setAdapter(cityAdapter);
    }

    private void updateDistrictSpinner(String city) {
        List<String> districts = cityDistrictMap.get(city);
        ArrayAdapter<String> districtAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, districts);
        districtAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnDistrict.setAdapter(districtAdapter);
    }

    private void setupData() {
        try {
            // 打开 assets 目录下的文件
            InputStream inputStream = getContext().getAssets().open("city_data.csv");
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

            String line;
            provinceCityMap.clear();
            cityDistrictMap.clear();
            districtIdMap.clear();

            while ((line = reader.readLine()) != null) {
                // 跳过 CSV 文件的标题行（如果有标题）
                if (line.startsWith("areacode")) continue;

                // 分割 CSV 的每一行
                String[] parts = line.split(",");
                if (parts.length < 13) continue;

                // 提取对应字段
                String province = parts[10];  // 省份
                String city = parts[3];       // 城市名称
                String district = parts[5];   // 区/县名称
                String districtId = parts[1]; // districtcode 对应为 district_id

                // 构建省份到城市的映射
                provinceCityMap.putIfAbsent(province, new ArrayList<>());
                if (!provinceCityMap.get(province).contains(city))
                    provinceCityMap.get(province).add(city);

                // 构建城市到区/县的映射
                cityDistrictMap.putIfAbsent(city, new ArrayList<>());
                if (!cityDistrictMap.get(city).contains(district))
                    cityDistrictMap.get(city).add(district);

                // 构建区/县到 district_id 的映射
                districtIdMap.put(district, districtId);
            }
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // 读取并修改user.txt文件中的密码
    private String[] updatePasswordInFile(String newPassword) {
        try {
            // 打开assets中的user.txt文件
            InputStream inputStream = requireContext().getAssets().open("user.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

            // 读取文件中的用户名和密码
            String line = reader.readLine();
            reader.close();

            if (line != null) {
                // 假设user.txt中的用户名和密码是以冒号分隔的
                String[] credentials = line.split(":");
                String username = credentials[0];

                // 修改密码
                String updatedLine = username + ":" + newPassword;
                Log.d("TAG", "updatePasswordInFile: " + newPassword);
                // 获取应用的私有存储路径
                FileOutputStream fos = requireContext().openFileOutput("user.txt", Context.MODE_PRIVATE);
                OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
                osw.write(updatedLine);
                osw.flush();
                fos.flush();
                osw.close();
                fos.close();

                return new String[]{username, newPassword};
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return null; // 返回null表示修改失败
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, REQUEST_PICK_IMAGE);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_PICK_IMAGE && resultCode == getActivity().RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver(), imageUri);
                ivUserAvatar.setImageBitmap(bitmap);
                sharedPreferences.edit().putString("userAvatarUri", imageUri.toString()).apply();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void showNotification(String message) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel("user_settings", "用户设置", NotificationManager.IMPORTANCE_DEFAULT);
            NotificationManager manager = getContext().getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(getContext(), "user_settings")
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("通知")
                .setContentText(message)
                .setAutoCancel(true);
        NotificationManager manager = (NotificationManager) getContext().getSystemService(Context.NOTIFICATION_SERVICE);
        manager.notify(1, builder.build());
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(SettingViewModel.class);
        // TODO: Use the ViewModel
    }

}