
## Project Architecture

This is a **Kotlin Multiplatform project** targeting Android and iOS with a paused server prototype. Modules:

- **`/shared`** - Shared Kotlin code across platforms (common business logic, data models, expect/actual abstractions)
- **`/composeApp`** - Compose Multiplatform UI shared between Android and iOS
- **`/iosApp`** - iOS-specific SwiftUI wrapper and entry point
- **`/server`** - Ktor server prototype (deprioritized for now)

The project uses **typesafe project accessors** (`projects.shared`) for inter-module dependencies enabled by `TYPESAFE_PROJECT_ACCESSORS` feature preview in `settings.gradle.kts`.

## Key Commands

### Build Commands
```bash
# Assemble Android debug build
./gradlew :composeApp:assembleDebug

# Run shared logic tests
./gradlew :shared:test

# Run Compose Multiplatform UI tests
./gradlew :composeApp:test

# Optional full verification
./gradlew clean build
```

### Development Commands
```bash
# Launch Android app on device/emulator
./gradlew :composeApp:installDebug

# Sync iOS project in Xcode
open iosApp/AniListApp.xcodeproj

# Generate KMM cinterop metadata (if needed)
./gradlew :shared:packForXcode
```

### iOS Development
iOS development requires Xcode. Open the `/iosApp` directory in Xcode to build and run the iOS application.

## Dependency Management

The project uses **version catalogs** (`gradle/libs.versions.toml`) for comprehensive dependency management across all modules.

### Key Version Information
- **Kotlin**: 2.2.10
- **Compose Multiplatform**: 1.8.2
- **Ktor Client**: 3.2.3
- **Android Gradle Plugin**: 8.12.2
- **Android SDK**: min 27, target/compile 36
- **JVM target**: 11 (shared module + tooling)

### Important Library Alias Patterns

When referencing dependencies in `build.gradle.kts` files, use these exact patterns from the version catalog:

**Client dependencies:**
- Ktor client bundle: `libs.bundles.ktor` (includes core, content-negotiation, auth, logging, serialization)
- Individual clients: `libs.ktor.client.okhttp` (Android), `libs.ktor.client.darwin` (iOS)

**UI dependencies:**
- Coil bundle: `libs.bundles.coil` (includes compose, core, network adapters)
- Koin DI: `libs.koin.core`, `libs.koin.compose`, `libs.koin.compose.viewmodel`
- Navigation: `libs.jetbrains.compose.navigation`

**Common patterns:**
- Use dots (`.`) not dashes (`-`) in library aliases
- Plugin aliases: `libs.plugins.kotlinMultiplatform`, `libs.plugins.composeMultiplatform`
- Version access: `libs.versions.android.compileSdk.get().toInt()`

### Key Bundles Available
- `libs.bundles.ktor` - Complete Ktor client setup (core, content-negotiation, auth, logging, serialization)
- `libs.bundles.coil` - Complete Coil image loading setup (compose, core, network adapters)

## Development Setup

- **Shared constants**: `shared/src/commonMain/kotlin/.../Constants.kt`
- **Main UI entry**: `composeApp/src/commonMain/kotlin/.../App.kt`
- **Server module**: `server/` directory (initiative on hold)

## Code Architecture Patterns

### Shared Module Structure
The shared module uses Kotlin Multiplatform's expect/actual pattern for platform-specific implementations:
- **Common code**: `shared/src/commonMain/kotlin/`
- **Platform implementations**: `shared/src/{androidMain,iosMain,jvmMain}/kotlin/`
- Platform interface defined in `Platform.kt` with platform-specific implementations

### Package Structure
All Kotlin source follows consistent package structure: `com.viniciuscoscia.anilistapp`

### Testing Structure
- **Shared tests**: `shared/src/commonTest/kotlin/`
- **ComposeApp tests**: `composeApp/src/commonTest/kotlin/`
- **Android instrumentation/UI tests**: `composeApp/src/androidInstrumentedTest/` (configure when needed)
- **iOS tests**: Create Swift/Kotlin tests in `/iosApp` or `shared/src/iosTest` as features grow
- Use `libs.kotlin.test` for common utilities and coroutine test helpers

## Platform-Specific Notes

### Android
- **Activity**: `composeApp/src/androidMain/kotlin/.../MainActivity.kt`
- **Min SDK**: 27, **Target SDK**: 36

### iOS
- **View Controller**: `composeApp/src/iosMain/kotlin/.../MainViewController.kt`
- **Swift entry point**: `/iosApp` directory (requires Xcode)

### Server (Future)
- Ktor prototype lives in `server/` for later exploration; no active development.

## Build Configuration

The project root `build.gradle.kts` defines all plugins with `apply false` to avoid loading in multiple classloaders. Individual modules apply needed plugins using the version catalog aliases.

Key plugins used:
- `kotlinMultiplatform` - Shared and composeApp modules
- `androidApplication`/`androidLibrary` - Android targets
- `composeMultiplatform` + `composeCompiler` - Compose UI
- `jetbrains.kotlin.serialization` - JSON serialization
- `ksp` - Annotation processing when needed (Room optional)

## Quality Assurance Commands

### Before Each Commit
```bash
# Verify Android build
./gradlew :composeApp:assembleDebug

# Run shared + UI unit tests
./gradlew :shared:test :composeApp:test

# Optional clean rebuild
./gradlew clean build
```

### Periodic Checks
```bash
# iOS refresh (after shared changes)
./gradlew :shared:packForXcode

# Detekt or lint (if configured)
./gradlew detekt lintKotlin
```

Focus on building a polished mobile portfolio backed by consistent practice and documentation.

## Collaboration Notes

- **Mobile focus**: Prioritize Android and iOS clients; rely on the AniList GraphQL API as the primary anime data source.
- **Professional growth**: Build portfolio pieces, stay active on LinkedIn, contribute to OSS, and schedule regular algorithms/DS practice.
- **Language coaching**: Track recurring English mistakes, categorize them (grammar, phrasing, etc.), and log each occurrence here instead of giving real-time feedback.

### Language Mistake Log
- _No recurring items logged yet._
