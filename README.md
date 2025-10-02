# AniList Multiplatform App 🚀

> A comprehensive portfolio project demonstrating modern mobile architecture, Kotlin Multiplatform development, and production-ready app practices.

## 🎯 Project Overview

This project is a complete **anime/manga tracking application** built with **Kotlin Multiplatform**, targeting Android and iOS experiences backed by shared business logic. We are currently focusing exclusively on the mobile apps, using the AniList GraphQL API as the authoritative source for anime data.

### 🌟 What Makes This Special

- **Compose Multiplatform UI**: Shared UI layer that feels native on Android and iOS.
- **Unified Kotlin Business Logic**: Reuse networking, domain, and state handling across platforms.
- **AniList GraphQL Integration**: Direct access to rich anime data with strongly typed GraphQL queries.
- **Mobile-First Craftsmanship**: Focus on smooth interactions, offline support, and platform polish.
- **Portfolio-Driven Development**: Documented roadmap that highlights production-ready mobile skills.

## 🏗️ Architecture Overview

### System Architecture
```
┌─────────────────────────────────────────────┐
│               Platform Apps                 │
│  ┌───────────────┐      ┌───────────────┐   │
│  │ Android Entry │      │   iOS Entry   │   │
│  │   (Kotlin)    │      │    (Swift)    │   │
│  └───────┬───────┘      └───────┬───────┘   │
│          │                      │           │
└──────────┼──────────────────────┼───────────┘
           │                      │
┌──────────▼──────────────────────▼───────────┐
│         Compose Multiplatform UI            │
│           (Shared UI Layer)                 │
└──────────────────────┬──────────────────────┘
                       │
           ┌───────────▼───────────┐
           │  Shared KMP Modules   │
           │ (domain + networking) │
           └───────────┬───────────┘
                       │
           ┌───────────▼───────────┐
           │  AniList GraphQL API  │
           └───────────────────────┘
```

### Clean Architecture
The project follows Clean Architecture principles to ensure separation of concerns, testability, and maintainability:

```
┌───────────────────────────────────────────────────────────────┐
│                      Presentation Layer                       │
│  ┌─────────────────────────────────────────────────────────┐  │
│  │                     UI Components                       │  │
│  │  (Compose UI, ViewModels, States, Effects, Navigation)  │  │
│  └────────────────────────────┬────────────────────────────┘  │
└────────────────────────────────┼────────────────────────────────┘
                                 │
                                 ▼
┌───────────────────────────────────────────────────────────────┐
│                        Domain Layer                           │
│  ┌─────────────────────────────────────────────────────────┐  │
│  │                    Business Logic                       │  │
│  │  (Use Cases, Domain Models, Repository Interfaces)      │  │
│  └────────────────────────────┬────────────────────────────┘  │
└────────────────────────────────┼────────────────────────────────┘
                                 │
                                 ▼
┌───────────────────────────────────────────────────────────────┐
│                         Data Layer                            │
│  ┌─────────────────────────────────────────────────────────┐  │
│  │                    Implementation                       │  │
│  │  (API Clients, DB, Repository Implementations, Mappers) │  │
│  └─────────────────────────────────────────────────────────┘  │
└───────────────────────────────────────────────────────────────┘
```

#### Layer Responsibilities:

1. **Presentation Layer** - Handles UI and user interactions
   - Compose UI components
   - ViewModels with MVI pattern
   - State management
   - Navigation

2. **Domain Layer** - Contains business logic and rules
   - Use cases (application-specific business rules)
   - Domain models (entity objects)
   - Repository interfaces (abstraction for data operations)
   - Business validation rules

3. **Data Layer** - Manages data sources and their coordination
   - Repository implementations
   - Remote data sources (AniList GraphQL API)
   - Local data sources (caching)
   - Data mappers (converts between data and domain models)

### Technology Stack

#### **Compose Multiplatform UI**
- **UI Framework**: Compose Multiplatform + Material styling
- **State**: MVI-inspired architecture with coroutines/Flow
- **Navigation**: Compose Navigation (Android) and stack-based flows (iOS)
- **Image Loading**: Coil (Android) and KMM-compatible solutions for iOS

#### **Shared Kotlin Modules**
- **Networking**: Ktor client with AniList GraphQL endpoint
- **Serialization**: Kotlinx Serialization
- **Dependency Injection**: Koin
- **Caching**: In-memory + local persistence (to be implemented)

#### **Mobile Tooling**
- **Android**: Android Studio, Gradle, and emulator targets
- **iOS**: Xcode, Kotlin/Native, and SwiftUI bridge
- **Testing**: Kotlin Test for shared logic, platform-specific UI tests (planned)

## 🚀 Getting Started

### Prerequisites
- **JDK 11+**
- **Android Studio** (for Android development)
- **Xcode** (for iOS development)
- **Kotlin Multiplatform Mobile plugin** (optional but helpful)

### Quick Start

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd AniListApp
   ```

2. **Build Android app**
   ```bash
   ./gradlew :composeApp:assembleDebug
   ```

3. **Run iOS app**
   - Open `/iosApp` in Xcode
   - Build and run the project

### Build Commands

#### **Mobile Modules**
```bash
# Assemble Android debug build
./gradlew :composeApp:assembleDebug

# Run shared logic tests
./gradlew :shared:test

# Run Compose Multiplatform UI tests
./gradlew :composeApp:test

# Optional: full project verification
./gradlew clean build
```

## 📱 Features Roadmap

### **Phase 1: Mobile Foundation (Current)**
- [x] Kotlin Multiplatform project setup
- [ ] Integrate AniList GraphQL client and fetch curated lists (popular, seasonal)
- [ ] Display anime catalog in Compose UI with loading/empty/error states
- [ ] Wire Android Activity and iOS ViewController to shared UI

### **Phase 2: Discovery & Details**
- [ ] Search with filters (season, year, format, status)
- [ ] Genre and tag browsing powered by AniList metadata
- [ ] Trending and top-rated sections driven by AniList queries
- [ ] Anime detail screen with synopsis, staff/cast, trailers, and related titles
- [ ] Episode release schedule with last-viewed state persistence

### **Phase 3: Engagement & Polish**
- [ ] Favorites/watchlist persistence (local storage)
- [ ] Basic progress tracking per title
- [ ] Lightweight recommendations using related media
- [ ] Offline caching for recent lists and pagination support
- [ ] Pull-to-refresh, adaptive layouts, and accessibility improvements

## 🏛️ Project Structure

### Clean Architecture Module Separation

The project is organized into modules that reflect the Clean Architecture layers:

```
AniListApp/
├── shared/                 # Shared Kotlin Multiplatform code
│   ├── src/
│   │   ├── commonMain/
│   │   │   ├── kotlin/com/viniciuscoscia/anilistapp/
│   │   │   │   ├── domain/           # Domain Layer
│   │   │   │   │   ├── model/        # Domain models (entities)
│   │   │   │   │   ├── repository/   # Repository interfaces
│   │   │   │   │   └── usecase/      # Business logic use cases
│   │   │   │   │
│   │   │   │   ├── data/             # Data Layer
│   │   │   │   │   ├── api/          # API clients and DTOs
│   │   │   │   │   ├── repository/   # Repository implementations
│   │   │   │   │   ├── mapper/       # Data <-> Domain mappers
│   │   │   │   │   └── cache/        # Common caching logic
│   │   │   │   │
│   │   │   │   └── di/               # Dependency injection
│   │   │   │
│   │   ├── androidMain/    # Android-specific implementations
│   │   │   └── kotlin/com/viniciuscoscia/anilistapp/
│   │   │       └── data/             # Android-specific data implementations
│   │   │           └── cache/        # Android-specific caching
│   │   │
│   │   ├── iosMain/        # iOS-specific implementations
│   │   │   └── kotlin/com/viniciuscoscia/anilistapp/
│   │   │       └── data/             # iOS-specific data implementations
│   │   │           └── cache/        # iOS-specific caching
│   │   │
│   │   └── jvmMain/        # JVM/Server-specific implementations (paused)
│   │
├── composeApp/             # Presentation Layer with Compose Multiplatform
│   ├── src/
│   │   ├── commonMain/
│   │   │   └── kotlin/com/viniciuscoscia/anilistapp/
│   │   │       ├── ui/               # UI components
│   │   │       │   ├── home/         # Home screen components
│   │   │       │   ├── detail/       # Detail screen components
│   │   │       │   └── common/       # Shared UI components
│   │   │       │
│   │   │       ├── viewmodel/        # ViewModels
│   │   │       ├── navigation/       # Navigation components
│   │   │       └── theme/            # Theming and styling
│   │   │
│   │   ├── androidMain/    # Android-specific UI customizations
│   │   └── iosMain/        # iOS-specific UI adaptations
│   │
├── iosApp/                 # iOS application wrapper (SwiftUI bridge)
├── server/                 # Ktor backend prototype (on the shelf for later)
├── gradle/                 # Gradle configuration and dependencies
└── CLAUDE.md               # Development guidelines and commands
```

### Module Dependencies

The module dependencies follow the Clean Architecture dependency rule (dependencies point inward):

```
                  ┌───────────────────┐
                  │     Domain        │
                  │  (Core Business)  │
                  └───────────────────┘
                          ▲
                          │
                          │ Depends on
                          │
┌───────────────┐  ┌──────┴────────┐  ┌───────────────┐
│  Android UI   │  │      Data     │  │    iOS UI     │
│  (composeApp) │◄─┤  (Repositories)│─►│   (iosApp)    │
└───────────────┘  └───────────────┘  └───────────────┘
```

### Key Architectural Decisions:

1. **Domain Module**: Contains pure Kotlin code with no dependencies on any framework or platform-specific code. It defines the core business logic and entities.

2. **Data Module**: Implements the repository interfaces defined in the domain module. Depends on the domain module but has no knowledge of the UI layer.

3. **Presentation Module(s)**: Contains the UI layer with Compose Multiplatform. Depends on the domain module to access use cases and models, but has no direct dependency on the data module.

4. **Cross-cutting Concerns**: Dependency injection, logging, and other cross-cutting concerns are implemented with careful consideration to maintain layer separation.

5. **Platform-specific Implementations**: Use the expect/actual pattern in Kotlin Multiplatform to implement platform-specific code, especially for caching, file access, and other platform-dependent features.

### Clean Architecture in a Kotlin Multiplatform Context

Adapting Clean Architecture to Kotlin Multiplatform requires some specific considerations:

1. **Package-Based Modularization**:
   - Instead of separate Gradle modules for each layer, we use package structure within the shared module to represent architectural layers
   - This approach reduces build complexity while maintaining architectural separation
   - Internal visibility modifiers help enforce boundaries between layers

2. **Cross-Platform Domain Layer**:
   - Domain layer is 100% shared across platforms
   - All business logic lives here with no platform dependencies
   - Pure Kotlin coroutines for asynchronous operations

3. **Platform-Specific Data Implementations**:
   - Repository interfaces defined in domain layer
   - Common implementation logic in `commonMain`
   - Platform-specific storage handled via expect/actual pattern

4. **MVI Pattern for Presentation**:
   - Model-View-Intent pattern for UI state management
   - Unidirectional data flow from ViewModels to UI
   - Compose Multiplatform for shared UI implementation

5. **Dependency Injection Strategy**:
   - Koin for dependency injection across all layers
   - Platform-specific modules injected where needed
   - Module hierarchy mirrors Clean Architecture layers

## 🎯 Learning Objectives

This project demonstrates proficiency in:

### **Mobile & Multiplatform Skills**
- **Compose Multiplatform** for shared UI and platform adaptations.
- **Kotlin Multiplatform** for shared domain, data, and state management.
- **AniList GraphQL integration** with Kotlinx Serialization and Ktor client.
- **Offline-ready architecture** with caching, pagination, and resilient networking (in progress).
- **Platform polish** including navigation, theming, accessibility, and performance tuning.

### **Testing & Quality**
- Shared unit testing with `kotlin.test` and coroutine test utilities.
- Snapshot and UI testing strategies for Compose Multiplatform (planned).
- Continuous verification via Gradle tasks and GitHub Actions templates (future enhancement).

### **Professional Development**
- Building a public portfolio of mobile-first work.
- Maintaining an active LinkedIn presence to showcase milestones.
- Contributing to open-source Kotlin/Compose projects.
- Practicing algorithms and data structures for interviews and client work.
- Documenting learnings to reinforce long-term retention.

## 🤝 Contributing

This is a portfolio project, but contributions are welcome! Please read the contributing guidelines and feel free to submit issues or pull requests.

## 🔗 External APIs

- **AniList GraphQL API (primary data source)**: https://docs.anilist.co/guide/introduction — powers anime and manga data across the mobile experiences.

---

**Built with ❤️ using Kotlin Multiplatform**

*This project captures a mobile developer's journey toward polished Android and iOS experiences powered by shared Kotlin code.*
