package com.example.WeatherWise.common.tools;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;

public class BreakRuleTools {
    public static int dip2px(Context context, float dpValue) {
        final float scale = context.getResources().getDisplayMetrics().density;
        return (int) (dpValue * scale + 0.5f);
    }

    public static int[] useStreamlist2Array(List<Integer> list) {

        int[] arrays = list.stream().filter(integer -> integer != null).mapToInt(i -> i).toArray();
        return arrays;
    }

    // 工具方法：将 List 转为逗号分隔的字符串
    private static String listToString(List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) sb.append(","); // 在元素之间添加逗号
        }
        return sb.toString();
    }

    // 工具方法：将逗号分隔的字符串转为 List<Integer>
    private static List<Integer> stringToList(String str) {
        List<Integer> list = new ArrayList<>();
        if (str != null && !str.isEmpty()) { // 确保字符串不为空
            String[] parts = str.split(","); // 按逗号分割字符串
            for (String part : parts) list.add(Integer.parseInt(part.trim())); // 转换为整数并添加到列表
        }
        return list;
    }

}
