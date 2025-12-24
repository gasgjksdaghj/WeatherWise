package com.example.WeatherWise.utils;

import android.util.Log;
import android.widget.ImageView;

import com.example.WeatherWise.R;

/**
 * 天气工具类
 *
 * @author gzj
 */
public class WeatherUtil {

    /**
     * 根据传入的状态码修改填入的天气图标
     *
     * @param weatherStateIcon 显示的ImageView
     * @param code             天气状态码
     */
    public static void changeIcon(ImageView weatherStateIcon, String code) {
        switch (code) {
            //晴
            case "晴":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_100);
                break;
            //多云
            case "多云":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_101);
                break;
            //少云
            case "少云":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_102);
                break;
            //晴间多云
            case "晴间多云":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_103);
                break;
            //阴 V7
            case "阴":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_104);
                break;
            //晴 晚上  V7
            case "晚晴":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_150);
                break;
            //晴间多云 晚上  V7
            case "晚晴间多云":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_153);
                break;
            //阴 晚上  V7
            case "晚阴":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_154);
                break;
            //有风
            case "有风":
                //微风
            case "微风":
                //和风
            case "和风":
                //清风
            case "清云":
                //因为这几个状态的图标是一样的
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_200);
                break;
            //平静
            case "平静":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_201);
                break;
            //强风/劲风
            case "强风/劲风":
                //疾风
            case "疾风":
                //大风
            case "大风":
                //因为这几个状态的图标是一样的
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_205);
                break;
            //烈风
            case "烈风":
                //风暴
            case "风暴":
                //狂爆风
            case "狂爆风":
                //飓风
            case "飓风":
                //龙卷风
            case "龙卷风":
                //热带风暴
            case "热带风暴":
                //因为这几个状态的图标是一样的
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_208);
                break;
            //阵雨
            case "阵雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_300);
                break;
            //强阵雨
            case "强阵雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_301);
                break;
            //雷阵雨
            case "雷阵雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_302);
                break;
            //强雷阵雨
            case "强雷阵雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_303);
                break;
            //雷阵雨伴有冰雹
            case "雷阵雨伴有冰雹":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_304);
                break;
            //小雨
            case "小雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_305);
                break;
            //中雨
            case "中雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_306);
                break;
            //大雨
            case "大雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_307);
                break;
            //极端降雨
            case "极端降雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_312);
                break;
            //毛毛雨/细雨
            case "毛毛雨/细雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_309);
                break;
            //暴雨
            case "暴雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_310);
                break;
            //大暴雨
            case "大暴雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_311);
                break;
            //特大暴雨
            case "特大暴雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_312);
                break;
            //冻雨
            case "冻雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_313);
                break;
            //小到中雨
            case "小到中雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_306);
                break;
            //中到大雨
            case "中到大雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_307);
                break;
            //大到暴雨
            case "大到暴雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_310);
                break;
            //大暴雨到特大暴雨
            case "大暴雨到特大暴雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_312);
                break;
            //雨
            case "雨":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_399);
                break;
            //小雪
            case "小雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_400);
                break;
            //中雪
            case "中雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_401);
                break;
            //大雪
            case "大雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_402);
                break;
            //暴雪
            case "暴雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_403);
                break;
            //雨夹雪
            case "雨夹雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_404);
                break;
            //雨雪天气
            case "雨雪天气":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_405);
                break;
            //阵雨夹雪
            case "阵雨夹雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_406);
                break;
            //阵雪
            case "阵雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_407);
                break;
            //小到中雪
            case "小到中雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_408);
                break;
            //中到大雪
            case "中到大雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_409);
                break;
            //大到暴雪
            case "大到暴雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_410);
                break;
            //雪
            case "雪":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_499);
                break;
            //薄雾
            case "薄雾":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_500);
                break;
            //雾
            case "雾":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_501);
                break;
            //霾
            case "霾":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_502);
                break;
            //浮尘
            case "浮尘":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_503);
                break;
            //扬沙
            case "扬沙":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_504);
                break;
            //沙尘暴
            case "沙尘暴":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_507);
                break;
            //强沙尘暴
            case "强沙尘暴":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_508);
                break;
            //浓雾
            case "浓雾":
                //强浓雾
            case "强浓雾":
                //大雾
            case "大雾":
                //特强浓雾
            case "特强浓雾":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_509);
                break;
            //中度霾
            case "中度霾":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_511);
                break;
            //重度霾
            case "重度霾":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_512);
                break;
            //严重霾
            case "严重霾":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_513);
                break;
            //热
            case "热":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_900);
                break;
            //冷
            case "冷":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_901);
                break;
            //未知
            case "未知":
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_999);
                break;
            default:
                weatherStateIcon.setBackgroundResource(R.mipmap.icon_999);
                break;
        }
    }


}
