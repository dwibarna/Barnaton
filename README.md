<div align="center">

# 🎬 Barnaton

**A modern, multi-module Android movie discovery app — built for smooth browsing, in-app trailers, and offline-resilient performance.**

[![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?style=flat-square&logo=android&logoColor=white)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Architecture](https://img.shields.io/badge/Architecture-Multi--Module-orange?style=flat-square)](https://developer.android.com/topic/modularization)
[![API](https://img.shields.io/badge/Powered%20by-TMDB%20API-01B4E4?style=flat-square&logo=themoviedatabase&logoColor=white)](https://www.themoviedb.org/)
[![Min SDK](https://img.shields.io/badge/Min%20SDK-24%2B-blue?style=flat-square)](https://developer.android.com/studio/releases/platforms)

</div>

---

## ✨ Overview

Finding your next movie shouldn't feel like a chore. **Barnaton** delivers what's playing in theaters, curated genre catalogs, instant search, in-app YouTube trailers, and community reviews inside a fast, Material 3 Android experience.

Designed with both **user experience** and **production-grade Android engineering** in mind, Barnaton pairs a responsive UI with a scalable multi-module architecture, Room-backed fallback caching, and unit-tested business logic.

---

## 🚀 Key Features

- **Now Playing & Instant Search** — Discover what's currently in theaters or search any movie title in seconds.
- **Endless Genre Discovery** — Explore genre catalogs with smooth infinite scrolling—no pagination buttons, no interruptions.
- **Rich Movie Details & In-App Trailers** — Read synopses, inspect genre tags, and stream official YouTube trailers directly inside the app.
- **Paginated Community Reviews** — Browse real viewer reviews seamlessly before deciding what to watch.
- **Pull-to-Refresh & Resilient UX** — Thoughtful loading, empty, and one-tap retry states keep the experience smooth even on unstable networks.

---

## 🧠 Engineering Highlights

- **Clean Multi-Module Architecture** — Decoupled feature, data, database, network, and pure-Kotlin domain layers for faster builds, clear ownership, and easy scalability.
- **Offline-Resilient Caching** — Network-first data fetching with automatic **Room** fallback for genres and now-playing movies when connectivity is unavailable.
- **Efficient Pagination** — Powered by **Jetpack Paging 3** with custom paging sources and reactive load-state handling for large movie and review lists.
- **Type-Safe Navigation & DI** — **Navigation Component (Safe Args)** for compile-time argument safety and **Hilt (KSP)** for clean dependency injection.
- **Tested Presentation & Data Layers** — Unit tests covering ViewModels, Repositories, and PagingSources with **JUnit 4**, **Coroutines Test**, **Paging Testing**, and **Mockito**.

---

## 🏗️ Architecture

Barnaton follows a layered **multi-module** structure with a pure-Kotlin domain module at its core:

```mermaid
flowchart TD
    app[":app"] --> feature[":feature:movies"]
    app --> data[":core:data"]
    app --> network[":core:network"]
    app --> database[":core:database"]
    app --> model[":core:model"]

    feature --> data
    feature --> model

    data --> network
    data --> database
    data --> model

    database --> model
```

| Module | Responsibility |
| :--- | :--- |
| `:app` | Application entry point, main navigation host, and Material 3 theming |
| `:feature:movies` | Movie discovery, search, details, trailer playback, and review screens |
| `:core:data` | Repository orchestration, Paging 3 streams, offline fallback, and mappers |
| `:core:database` | Local persistence and caching powered by Room |
| `:core:network` | TMDB API client, authentication interceptor, and serialized response models |
| `:core:model` | Pure Kotlin domain models and unified UI/error state wrappers |

---

## 🛠️ Tech Stack

- **Language & Async:** Kotlin, Coroutines & Flow
- **UI & Navigation:** Material 3, ViewBinding, ConstraintLayout, RecyclerView, SwipeRefreshLayout, Navigation Component (Safe Args)
- **Data & Persistence:** Jetpack Paging 3, Room (KSP)
- **Networking & Serialization:** Retrofit, OkHttp, Kotlinx Serialization
- **Media & Images:** Coil, Android YouTube Player
- **DI & Unit Testing:** Hilt (KSP), JUnit 4, `kotlinx-coroutines-test`, `paging-testing`, Mockito (`mockito-kotlin`)

---

## ⚡ Getting Started

### Prerequisites

- **Android Studio** (JDK 17+)
- Android SDK (`compileSdk` 36, `minSdk` 24)
- A free API key from [The Movie Database (TMDB)](https://www.themoviedb.org/settings/api)

### Setup

1. **Clone the repository** and open it in Android Studio.
2. **Configure your environment** by copying `local.properties.example` to `local.properties` and adding your Android SDK path and TMDB key:
   ```properties
   sdk.dir=/path/to/Android/Sdk
   TMDB_API_KEY=your_tmdb_api_key
   ```
   > Both TMDB **v3 API keys** and **v4 Read Access Tokens** are supported.
3. **Sync Gradle** and run `:app` on an emulator or physical device.

---

## 🧪 Build & Test

Run the debug build and unit test suite from the terminal:

**macOS / Linux:**
```bash
./gradlew assembleDebug testDebugUnitTest
```

**Windows (PowerShell):**
```powershell
.\gradlew.bat assembleDebug testDebugUnitTest
```
