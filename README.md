<div align="center">

<img src="app/src/main/res/drawable/ic_launcher_foreground.xml" width="96" height="96" alt="VELORA Logo"/>

# VELORA
### Personal Productivity & Life Organizer

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Material_3-6750A4?style=flat-square&logo=materialdesign&logoColor=white" />
  <img src="https://img.shields.io/badge/Architecture-MVVM-orange?style=flat-square" />
  <img src="https://img.shields.io/badge/Coroutines-7F52FF?style=flat-square" />
  <img src="https://img.shields.io/badge/Min_SDK-24-brightgreen?style=flat-square" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=flat-square&logo=android" />
  <img src="https://img.shields.io/badge/License-MIT-blue?style=flat-square" />
</p>

**An offline-first, reactive Android productivity application engineered with Clean Architecture, Jetpack Compose, Room, Hilt, and Kotlin Coroutines.**

[Features](#-features) • [Screenshots](#-screenshots) • [Architecture](#-architecture) • [Tech Stack](#-tech-stack) • [Getting Started](#-getting-started) • [Testing](#-testing)

</div>

---

## 📖 Overview

**VELORA** is a modern personal productivity and task management application crafted for clarity, speed, and zero-latency offline performance. Built around a **Deep Navy (`#080C18`), Electric Violet (`#7C3AED`), and Cyan (`#06B6D4`)** glassmorphic design system, it combines fluid spring micro-interactions with strict architectural separation.

---

## ✨ Features

- **📊 Daily Productivity Dashboard**
    - Dynamic time-based greeting and live date header.
    - Custom **Canvas** productivity pulse ring with gradient sweep, ambient radial glow, and smooth progress animations.
    - At-a-glance metrics for *Completed*, *Pending*, *Today*, and *Overdue* tasks.
- **✅ Full Task Lifecycle (CRUD)**
    - Create, edit, inspect, complete, and delete tasks seamlessly.
    - Instant **Undo Snackbar** recovery upon accidental task deletion.
- **🔍 Real-Time Search, Filtering & Sorting**
    - Live search across task titles and descriptions.
    - Multi-dimensional filtering by **Category** (*Work, Personal, Health, Finance, Learning, Other*), **Priority** (*Low, Medium, High, Urgent*), and **Status** (*All, Active, Completed*).
    - Flexible sorting by priority, due date, creation time, or alphabetical order.
- **🎨 Dynamic Theme Engine**
    - Instant switching between **Deep Navy Dark**, **Clean Light**, and **System Default** themes persisted via Jetpack DataStore.
- **📴 100% Offline-First**
    - Zero network dependency—all tasks and user preferences are persisted locally with reactive Kotlin `Flow` updates.

---

## 📱 Screenshots

<div align="center">

| Dashboard | Tasks & Filters | Create / Edit Task | Settings & Insights |
| :---: | :---: | :---: | :---: |
| <img src="docs/screenshots/dashboard.png" width="205" alt="Dashboard Screen"/> | <img src="docs/screenshots/tasks.png" width="205" alt="Tasks Screen"/> | <img src="docs/screenshots/editor.png" width="205" alt="Create Task Screen"/> | <img src="docs/screenshots/settings.png" width="205" alt="Settings Screen"/> |

</div>

---

## 🏗️ Architecture

VELORA strictly enforces **Clean Architecture** and **Unidirectional Data Flow (UDF)** across three decoupled layers:

```text
┌───────────────────────────────────────────────────────────────────────┐
│                         PRESENTATION LAYER                            │
│    Jetpack Compose Screens  ◄──── StateFlow ────►  Hilt ViewModels    │
│    (Dashboard • Tasks • TaskDetails • Settings)                       │
└──────────────────────────────────┬────────────────────────────────────┘
                                   │ invokes
                                   ▼
┌───────────────────────────────────────────────────────────────────────┐
│                           DOMAIN LAYER                                │
│    • Pure Kotlin Models (Task, TaskPriority, ProductivityStats)       │
│    • Single-Responsibility Use Cases (CRUD, Filter/Sort, Analytics)   │
│    • Repository Interfaces (TaskRepository, UserPreferencesRepo)      │
└──────────────────────────────────┬────────────────────────────────────┘
                                   ▲ implements
                                   │
┌───────────────────────────────────────────────────────────────────────┐
│                            DATA LAYER                                 │
│    • Repository Implementations                                       │
│    • Room Database (TaskEntity, TaskDao, VeloraDatabase)              │
│    • Jetpack Preferences DataStore (VeloraPreferencesDataSource)      │
└───────────────────────────────────────────────────────────────────────┘
```

### 📂 Package Structure

```text
com.dev.velora
├── core
│   ├── designsystem       # Color tokens, Typography, Spacing, VeloraCard, VeloraButton, VeloraTextField
│   ├── navigation         # Type-safe routes, NavHost & floating glassmorphic bottom bar
│   └── util               # DateTimeUtils & relative due-date formatters
├── data
│   ├── local
│   │   ├── dao            # Room Data Access Objects
│   │   ├── database       # VeloraDatabase setup
│   │   ├── datastore      # Preferences DataStore data source
│   │   └── entity         # Room entities
│   ├── mapper             # Bidirectional Entity <-> Domain mappers
│   └── repository         # Repository implementations
├── di                     # Dagger Hilt modules (DatabaseModule, RepositoryModule)
├── domain
│   ├── model              # Pure Kotlin domain models & enums (zero Android dependencies)
│   ├── repository         # Repository contracts
│   └── usecase            # Encapsulated business logic & validation
└── presentation
    ├── dashboard          # DashboardScreen, DashboardViewModel & Canvas Productivity Ring
    ├── tasks              # TasksScreen, TasksViewModel & expandable Filter/Sort panel
    ├── taskdetails        # Create/Edit Task screen, validation & Material 3 DatePicker
    └── settings           # Theme switcher, default sort preference & productivity stats
```

---

## 🛠️ Tech Stack

| Layer / Domain | Technology |
| :--- | :--- |
| **Language** | [Kotlin 2.1.0](https://kotlinlang.org) |
| **UI & Design** | [Jetpack Compose](https://android.com), [Material 3](https://material.io), Custom Canvas & Spring Animations |
| **Architecture** | Clean Architecture, MVVM, Unidirectional Data Flow (`StateFlow`) |
| **Dependency Injection** | [Dagger Hilt](https://dagger.dev) + KSP |
| **Local Persistence** | [Room Database](https://android.com), [Preferences DataStore](https://android.com) |
| **Concurrency** | [Kotlin Coroutines](https://kotlinlang.org) & `Flow` |
| **Build System** | Gradle Kotlin DSL + Version Catalog (`libs.versions.toml`) |
| **Testing** | [JUnit 4](https://junit.org), [MockK](https://mockk.io), [Turbine](https://github.com), `kotlinx-coroutines-test`, Compose UI Test |

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio Ladybug (2024.2.1)** or newer
- **JDK 17**
- **Android SDK**: Minimum API 26 (Android 8.0) • Target API 35

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/RaviYadavO4/Velora.git
   cd Velora
   ```

2. **Open in Android Studio**
    - Select **File → Open** and choose the cloned `Velora` directory.
    - Wait for Gradle to sync dependencies via `gradle/libs.versions.toml`.

3. **Build & Run**
    - Connect an Android device or launch an emulator (API 26+).
    - Click **Run** (`Shift + F10`) or execute:
      ```bash
      ./gradlew installDebug
      ```

---

## 🧪 Testing

VELORA includes unit tests across Use Cases, Repositories, and ViewModels alongside Compose UI component tests:

- **Run Unit Tests**
  ```bash
  ./gradlew testDebugUnitTest
  ```
- **Run Instrumentation & Compose UI Tests**
  ```bash
  ./gradlew connectedDebugAndroidTest
  ```

---

## 👨‍💻 Author

**Ravi Yadav**
- GitHub: [@RaviYadavO4](https://github.com/RaviYadavO4)

---

## 📄 License

Distributed under the **MIT License**. See [`LICENSE`](LICENSE) for more information.

---

<p align="center">
  Built with ❤️ by <strong>Ravi Yadav</strong> using Kotlin & Jetpack Compose
</p>
