<div align="center">

<img src="docs/velora_logo.png" width="96" height="96" alt="VELORA Logo"/>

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

**VELORA** is a modern personal productivity and task management application crafted for clarity, speed, and zero-latency offline performance. Built around a **Deep Navy (`#0A0F1D`), Electric Violet (`#8B5CF6`), and Cyan (`#22D3EE`)** glassmorphic design system, it combines fluid spring micro-interactions, custom Lottie animations, and strict architectural separation.

---

## ✨ Features

- **📊 Daily Productivity Dashboard**
    - Personalized time-based greeting (*Good morning, Ravi*) and live date header.
    - Custom **Canvas** productivity pulse ring with gradient sweep, ambient radial glow, and smooth progress animations.
    - At-a-glance metrics for *Completed*, *Pending*, *Today*, and *Overdue* tasks.
- **✅ Full Task Lifecycle & Swipe Gestures**
    - Create, edit, inspect, complete, and delete tasks seamlessly.
    - **Swipe Right** on any task card to toggle completion with Emerald visual feedback.
    - **Swipe Left** to delete with instant **Undo Snackbar** recovery.
- **🎞️ Custom Lottie Micro-Animations**
    - Context-aware vector animations (`velora_calm_orb`, `velora_radar_scan`, `velora_zen_spark`) for empty states and 100% daily completion celebrations.
- **🔍 Real-Time Search, Filtering & Sorting**
    - Live search across task titles and descriptions.
    - Multi-dimensional filtering by **Category** (*Work, Personal, Health, Finance, Learning, Other*), **Priority** (*Low, Medium, High, Urgent*), and **Status** (*All, Active, Completed*).
    - Flexible sorting by priority, due date, creation time, or alphabetical order.
- **🎨 Dynamic Theme Engine & Floating NavBar**
    - Instant switching between **Deep Navy Dark**, **Clean Light**, and **System Default** themes persisted via Jetpack DataStore.
    - Spring-animated floating glassmorphic capsule bottom navigation bar.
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

<pre>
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
</pre>

### 📂 Package Structure

<pre>
📁 com.dev.velora
├── 📁 core
│   ├── 📁 designsystem
│   │   ├── 🟣 VeloraColor.kt              # Serene Midnight, Violet & Cyan palette tokens
│   │   ├── 🟣 VeloraTypography.kt         # Material 3 type hierarchy
│   │   ├── 🟣 VeloraSpacing.kt            # Spacing & corner-radius CompositionLocals
│   │   ├── 🟣 VeloraCard.kt               # Soft-lit glassmorphic container
│   │   ├── 🟣 VeloraButton.kt             # Gradient CTA & secondary buttons
│   │   ├── 🟣 VeloraTextField.kt          # Outlined input with clear action
│   │   ├── 🟣 VeloraIconButton.kt         # Spring-animated glass icon button
│   │   ├── 🟣 VeloraTaskItemCard.kt       # Task card with animated checkbox & pills
│   │   ├── 🟣 VeloraSwipeableTaskCard.kt  # Swipe-to-complete & swipe-to-delete wrapper
│   │   └── 🟣 VeloraLottieAnimation.kt    # Reusable Lottie composition player
│   ├── 📁 navigation
│   │   ├── 🟣 VeloraDestination.kt        # Type-safe routes & bottom destinations
│   │   └── 🟣 VeloraAppShell.kt           # NavHost & floating glass capsule navbar
│   └── 📁 util
│       └── 🟣 DateTimeUtils.kt            # Relative due-date & overdue helpers
├── 📁 data
│   ├── 📁 local
│   │   ├── 📁 dao
│   │   │   └── 🟣 TaskDao.kt              # Room DAO queries & reactive Flows
│   │   ├── 📁 database
│   │   │   └── 🟣 VeloraDatabase.kt       # Room database configuration
│   │   ├── 📁 datastore
│   │   │   └── 🟣 VeloraPreferencesDataSource.kt # DataStore user settings
│   │   └── 📁 entity
│   │       └── 🟣 TaskEntity.kt           # Room SQLite table entity
│   ├── 📁 mapper
│   │   └── 🟣 TaskMapper.kt               # Bidirectional Entity <-> Domain mappers
│   └── 📁 repository
│       ├── 🟣 TaskRepositoryImpl.kt       # Task repository implementation
│       └── 🟣 UserPreferencesRepositoryImpl.kt # Preferences repository implementation
├── 📁 di
│   ├── 🟣 DatabaseModule.kt               # Hilt Room & DAO providers
│   └── 🟣 RepositoryModule.kt             # Hilt repository bindings
├── 📁 domain
│   ├── 📁 model
│   │   ├── 🟣 Task.kt                     # Core pure Kotlin task model
│   │   ├── 🟣 TaskCategory.kt             # Category enum
│   │   ├── 🟣 TaskPriority.kt             # Priority enum
│   │   ├── 🟣 TaskSortOption.kt           # Sort options enum
│   │   ├── 🟣 ThemeMode.kt                # Dark / Light / System enum
│   │   └── 🟣 ProductivityStats.kt        # Completion metrics model
│   ├── 📁 repository
│   │   ├── 🟣 TaskRepository.kt           # Task repository contract
│   │   └── 🟣 UserPreferencesRepository.kt # Preferences contract
│   └── 📁 usecase
│       ├── 🟣 AddTaskUseCase.kt           # Validation & task insertion
│       ├── 🟣 UpdateTaskUseCase.kt        # Validation & task updates
│       ├── 🟣 DeleteTaskUseCase.kt        # Single & bulk task deletion
│       ├── 🟣 GetTaskByIdUseCase.kt       # Single task observer
│       ├── 🟣 ToggleTaskCompletionUseCase.kt # Completion state toggle
│       ├── 🟣 GetFilteredTasksUseCase.kt  # Search, filter & sort engine
│       ├── 🟣 GetProductivityStatsUseCase.kt # Analytics calculator
│       └── 🟣 ManageUserPreferencesUseCase.kt # Name, theme & sort preferences
└── 📁 presentation
    ├── 📁 dashboard
    │   ├── 🟣 DashboardScreen.kt          # Home dashboard & Lottie celebration
    │   ├── 🟣 DashboardViewModel.kt       # Reactive dashboard StateFlow
    │   ├── 🟣 DashboardUiState.kt         # Immutable dashboard state
    │   └── 🟣 ProductivityOverviewCard.kt # Custom Canvas progress ring card
    ├── 📁 tasks
    │   ├── 🟣 TasksScreen.kt              # Task list, search, filters & swipe cards
    │   ├── 🟣 TasksViewModel.kt           # Reactive filter/sort & undo state
    │   └── 🟣 TasksUiState.kt             # Immutable tasks state
    ├── 📁 taskdetails
    │   ├── 🟣 TaskDetailsScreen.kt        # Create/Edit task form & sticky CTA
    │   ├── 🟣 TaskDetailsViewModel.kt     # Form state, validation & CRUD actions
    │   └── 🟣 TaskDetailsUiState.kt       # Immutable editor state
    └── 📁 settings
        ├── 🟣 SettingsScreen.kt           # Name input, theme switcher & analytics
        ├── 🟣 SettingsViewModel.kt        # Settings StateFlow & actions
        └── 🟣 SettingsUiState.kt          # Immutable settings state

📁 app/src/main/res/raw
├── 🟢 velora_calm_orb.json                # Breathing aurora orb animation
├── 🟢 velora_radar_scan.json              # Empty-state radar scan animation
└── 🟢 velora_zen_spark.json               # 100% completion checkmark spark
</pre>
---

## 🛠️ Tech Stack

| Layer / Domain | Technology |
| :--- | :--- |
| **Language** | [Kotlin 2.1.0](https://kotlinlang.org) |
| **UI & Design** | [Jetpack Compose](https://android.com), [Material 3](https://material.io), Custom Canvas & Spring Animations |
| **Animations** | [Lottie Compose 6.6.2](https://github.com) + Compose `graphicsLayer` & `animateContentSize` |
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
   <pre>git clone https://github.com/RaviYadavO4/Velora.git</pre>
cd Velora</pre>

2. **Open in Android Studio**
    - Select **File → Open** and choose the cloned `Velora` directory.
    - Wait for Gradle to sync dependencies via `gradle/libs.versions.toml`.

3. **Build & Run**
    - Connect an Android device or launch an emulator (API 26+).
    - Click **Run** (`Shift + F10`) or execute:
      <pre>./gradlew installDebug</pre>

---

## 🧪 Testing

VELORA includes unit tests across Use Cases, Repositories, and ViewModels alongside Compose UI component tests:

- **Run Unit Tests**
  <pre>./gradlew testDebugUnitTest</pre>

- **Run Instrumentation & Compose UI Tests**
  <pre>./gradlew connectedDebugAndroidTest</pre>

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