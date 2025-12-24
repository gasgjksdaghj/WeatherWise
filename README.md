# WeatherWise

一个功能完善的 Android 天气应用，提供实时天气查询、天气预报、地图定位等功能。

## 项目简介

WeatherWise 是一个基于 Android 平台开发的天气应用，集成了百度地图 SDK，提供准确的天气信息和便捷的用户体验。

## 主要功能

- **实时天气查询** - 查看当前位置或指定城市的实时天气信息
- **天气预报** - 提供未来多日的天气预报数据
- **地图定位** - 集成百度地图，支持地图浏览和位置定位
- **历史记录** - 保存查询历史，方便快速查看
- **用户登录** - 支持用户账号系统
- **个性化设置** - 提供多种设置选项，自定义应用体验
- **天气建议** - 根据天气情况提供出行建议

## 技术栈

- **开发语言**: Java
- **最低 SDK 版本**: Android API 24+
- **架构模式**: MVVM (Model-View-ViewModel)
- **第三方库**:
  - 百度地图 SDK (Baidu Maps SDK)
  - 高德地图 SDK (AMap SDK)
  - SQLite 数据库
  - Android Navigation Component
  - Material Design Components

## 项目结构

```
app/src/main/java/com/example/WeatherWise/
├── ui/                          # UI 层
│   ├── MainActivity.java        # 主活动
│   ├── login.java              # 登录页面
│   ├── weather/                # 天气模块
│   ├── map/                    # 地图模块
│   ├── history/                # 历史记录模块
│   ├── today/                  # 今日天气模块
│   ├── setting/                # 设置模块
│   └── notifications/          # 通知模块
├── adapter/                    # 适配器
├── api/                        # API 接口
├── SQLite/                     # 数据库
├── tools/                      # 工具类
└── utils/                      # 工具类
```
