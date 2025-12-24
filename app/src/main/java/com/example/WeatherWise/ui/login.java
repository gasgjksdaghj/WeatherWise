package com.example.WeatherWise.ui;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.WeatherWise.R;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class login extends AppCompatActivity {

    private static final String PREFS_NAME = "UserPrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_AUTO_LOGIN = "autoLogin";

    private EditText etUsername, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 假设这里直接判断用户名和密码为"admin"和"1234"，你可以根据实际需要替换为后端验证
                String username = etUsername.getText().toString();
                String password = etPassword.getText().toString();

                String[] correctCredentials = getCredentialsFromFile();

                // 验证用户名和密码是否匹配
                if (correctCredentials != null && correctCredentials[0].equals(username) && correctCredentials[1].equals(password)) {
                    // 登录成功，保存登录状态
                    SharedPreferences sharedPreferences = getSharedPreferences(login.PREFS_NAME, Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean(login.KEY_IS_LOGGED_IN, true);
                    editor.apply();

                    // 跳转到 MainActivity
                    Intent intent = new Intent(login.this, MainActivity.class);
                    startActivity(intent);
                    finish();  // 结束登录页面
                } else Toast.makeText(login.this, "用户名或密码错误", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // 从 assets 文件夹中读取用户名和密码
    private String[] getCredentialsFromFile() {
        try {
            // 打开 assets 中的 user.txt 文件
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(getAssets().open("user.txt")));

            // 读取文件中的一行，假设只有一行
            String line = reader.readLine();
            reader.close();

            // 使用 ":" 分割用户名和密码
            if (line != null) return line.split(":");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}