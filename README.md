<div align="center">
  <h1>Dresden Walks</h1>
  <p><strong>Discover Dresden, one step at a time.</strong></p>
  <p>An Android city guide for exploring landmarks and planning personalized walking tours.</p>

  ![Android](https://img.shields.io/badge/Android-3DDC84?style=flat-square&logo=android&logoColor=white)
  ![Java](https://img.shields.io/badge/Java-11-ED8B00?style=flat-square)
  ![Platform](https://img.shields.io/badge/Min%20SDK-24-607D8B?style=flat-square)
  ![Status](https://img.shields.io/badge/Status-In%20Development-D97706?style=flat-square)

  **Mobile Cartography · TU Dresden · Winter Semester 2026/27**
</div>

---

## About the Project

**Dresden Walks** is a mobile cartography course project designed for first-time visitors to Dresden. It brings together interactive maps, curated attraction information and personalized walking itineraries, helping visitors discover the city at their own pace.

The project focuses on three connected experiences: **explore the city**, **save favorite places**, and **plan a walk**.

## Planned Features

| Map & Location | Attractions & Filter | Favorites & Routes |
| :--- | :--- | :--- |
| Interactive, custom-styled map | Attraction search and category filters | Save and organize favorite places |
| GPS location and recentering | Photos and attraction details | Create custom favorite groups |
| Category-based map markers | Local SQLite attraction database | Recommended and custom walking routes |
| Walking-route polylines | Map and detail-page navigation | Single- and multi-stop route planning |

## Technology Stack

| Layer | Technology |
| :--- | :--- |
| Application | Android SDK · Java 11 |
| User interface | XML layouts · AndroidX · Material Components |
| Mapping (planned) | Google Maps SDK for Android |
| Location (planned) | GPS and Android location permissions |
| Local storage (planned) | SQLite |
| Routing (planned) | Walking-route API, e.g. OpenRouteService |
| Build system | Gradle · Kotlin DSL |

## Project Structure

The Android Studio project is located in [Dresden Walks Projekt](Dresden%20Walks%20Projekt/). Open that folder in Android Studio. The application structure separates user interfaces, data access, location services and route planning to support parallel development.

```text
Dresden-Walks-Android-App/
├── README.md
├── .gitignore
└── Dresden Walks Projekt/
    ├── app/
    │   ├── src/
    │   │   ├── main/
    │   │   │   ├── java/com/dresdenwalks/app/
    │   │   │   │   ├── MainActivity.java
    │   │   │   │   ├── model/
    │   │   │   │   ├── data/
    │   │   │   │   │   ├── local/          # SQLite and local data
    │   │   │   │   │   ├── remote/         # Routing API
    │   │   │   │   │   └── repository/     # Shared data access
    │   │   │   │   ├── ui/
    │   │   │   │   │   ├── common/         # Shared navigation
    │   │   │   │   │   ├── map/
    │   │   │   │   │   ├── filter/
    │   │   │   │   │   ├── attraction/
    │   │   │   │   │   ├── favorites/
    │   │   │   │   │   └── route/
    │   │   │   │   ├── location/           # GPS and permissions
    │   │   │   │   ├── routing/            # Route planning logic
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
    ├── build.gradle.kts
    └── settings.gradle.kts
```

## Development Teams · 开发分工

| Task | Packages | Responsibilities · 负责功能 |
| :--- | :--- | :--- |
| **01 — Map & Location** | `ui/map`, `ui/common`, `location` | 地图、GPS、Marker、路线绘制、公共导航栏 |
| **02 — Attractions & Filter** | `ui/filter`, `ui/attraction`, `data/local` | 景点数据、SQLite、搜索、分类、详情页 |
| **03 — Favorites & Route Planning** | `ui/favorites`, `ui/route`, `routing`, `data/remote` | 收藏、分组管理、步行路线规划、路线 API |
| **Shared modules** | `model`, `data/repository`, `util` | 统一数据模型、数据访问接口和工具类 |

## Development Roadmap

- [x] Define the project concept and module structure
- [ ] Establish shared navigation, models and SQLite schema
- [ ] Implement the map, GPS and attraction discovery
- [ ] Implement attraction details and favorites
- [ ] Integrate walking-route planning and map visualization
- [ ] Test and refine the complete visitor experience

> **Project status:** Currently in development. The features above describe the intended application, not a completed release.

---

<div align="center">
  <strong>Dresden Walks</strong><br>
  Mobile Cartography · TU Dresden<br>
  WS 2026/27
</div>
