# Dresden-Walks-Android-App
An Android walking guide for first-time visitors to Dresden, featuring interactive maps, attraction search, favorites, and walking route planning. Developed for the Mobile Cartography course at TU Dresden, WS 2026/27.

整体工程结构
Dresden Walks Projekt/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/dresdenwalks/app/
│   │   │   │   ├── MainActivity.java
│   │   │   │   ├── model/
│   │   │   │   ├── data/
│   │   │   │   │   ├── local/
│   │   │   │   │   ├── remote/
│   │   │   │   │   └── repository/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── common/
│   │   │   │   │   ├── map/
│   │   │   │   │   ├── filter/
│   │   │   │   │   ├── attraction/
│   │   │   │   │   ├── favorites/
│   │   │   │   │   └── route/
│   │   │   │   ├── location/
│   │   │   │   ├── routing/
│   │   │   │   └── util/
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── drawable/
│   │   │   │   ├── menu/
│   │   │   │   ├── raw/
│   │   │   │   ├── mipmap-*/
│   │   │   │   └── values/
│   │   │   ├── assets/
│   │   │   │   ├── data/
│   │   │   │   └── images/
│   │   │   └── AndroidManifest.xml
│   │   ├── test/
│   │   └── androidTest/
│   └── build.gradle.kts
├── docs/
│   └── architecture.md
├── gradle/

| 开发任务 | 主要代码目录 | 负责功能 |
|---|---|---|
| 任务一：Map & Location | `ui/map`、`ui/common`、`location` | 地图、GPS、Marker、路线绘制、公共导航栏 |
| 任务二：Attractions & Filter | `ui/filter`、`ui/attraction`、`data/local` | 景点数据、SQLite、搜索、分类、详情页 |
| 任务三：Favorites & Route Planning | `ui/favorites`、`ui/route`、`routing`、`data/remote` | 收藏、分组管理、步行路线规划、路线 API |
| 公共模块 | `model`、`data/repository`、`util` | 统一数据模型、数据访问接口和工具类 |
├── README.md
├── build.gradle.kts
└── settings.gradle.kts
