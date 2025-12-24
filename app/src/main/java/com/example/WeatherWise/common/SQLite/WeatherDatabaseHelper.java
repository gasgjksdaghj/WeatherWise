package com.example.WeatherWise.common.SQLite;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.WeatherWise.utils.CityWeather;

import java.util.ArrayList;
import java.util.List;

public class WeatherDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "weather.db";
    private static final int DATABASE_VERSION = 4; // 升级版本号

    public static final String TABLE_WEATHER = "weather";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_CITY = "city";
    public static final String COLUMN_HIGH_TEMPS = "high_temps";
    public static final String COLUMN_LOW_TEMPS = "low_temps";

    public WeatherDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_WEATHER + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + // 添加自增主键
                COLUMN_CITY + " TEXT, " +
                COLUMN_HIGH_TEMPS + " TEXT, " +
                COLUMN_LOW_TEMPS + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2)
            db.execSQL("ALTER TABLE " + TABLE_WEATHER + " ADD COLUMN " + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT");
        else {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_WEATHER);
            onCreate(db);
        }
    }

    // 插入数据
    public void insertWeather(String city, List<Integer> highTemps, List<Integer> lowTemps) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CITY, city);
        values.put(COLUMN_HIGH_TEMPS, listToString(highTemps));
        values.put(COLUMN_LOW_TEMPS, listToString(lowTemps));
        db.insert(TABLE_WEATHER, null, values);
        db.close();
    }

    // 查询所有数据
    public List<CityWeather> getAllWeather() {
        List<CityWeather> weatherList = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_WEATHER, null, null, null, null, null, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String city = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CITY));
                List<Integer> highTemps = stringToList(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HIGH_TEMPS)));
                List<Integer> lowTemps = stringToList(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOW_TEMPS)));
                weatherList.add(new CityWeather(city, highTemps, lowTemps));
            }
            cursor.close();
        }

        db.close();
        return weatherList;
    }

    // 查询最新的数据（按 ID 降序排列）
    public List<CityWeather> getLatestWeather(int limit) {
        SQLiteDatabase db = getReadableDatabase();
        List<CityWeather> cityWeatherList = new ArrayList<>();

        Cursor cursor = db.query(
                TABLE_WEATHER,
                null,
                null,
                null,
                null,
                null,
                COLUMN_ID + " DESC", // 按 ID 降序排列
                String.valueOf(limit) // 限制记录数量
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") String city = cursor.getString(cursor.getColumnIndex(COLUMN_CITY));
                @SuppressLint("Range") String highTempsStr = cursor.getString(cursor.getColumnIndex(COLUMN_HIGH_TEMPS));
                @SuppressLint("Range") String lowTempsStr = cursor.getString(cursor.getColumnIndex(COLUMN_LOW_TEMPS));

                List<Integer> highTemps = stringToList(highTempsStr);
                List<Integer> lowTemps = stringToList(lowTempsStr);

                cityWeatherList.add(new CityWeather(city, highTemps, lowTemps));
            } while (cursor.moveToNext());
            cursor.close();
        }

        db.close();
        return cityWeatherList;
    }

    // 工具方法：将 List 转为逗号分隔的字符串
    private String listToString(List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) sb.append(",");
        }
        return sb.toString();
    }

    // 工具方法：将逗号分隔的字符串转为 List
    private List<Integer> stringToList(String str) {
        List<Integer> list = new ArrayList<>();
        if (str != null && !str.isEmpty()) {
            String[] parts = str.split(",");
            for (String part : parts) list.add(Integer.parseInt(part.trim()));
        }
        return list;
    }
}
