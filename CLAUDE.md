# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Bookpedia is a Kotlin Multiplatform (KMP) project with Compose Multiplatform UI. Targets Android, iOS (native SwiftUI), and Desktop (JVM). Uses Ktor for networking, Room/SQLite for data persistence, Koin for DI, and Coil for image loading.

## Build & Run Commands

### Android
- Build debug APK: `./gradlew :androidApp:assembleDebug`
- Install & run: `./gradlew :androidApp:installDebug :androidApp:launchDebug`

### Desktop
- Run with hot reload: `./gradlew :desktopApp:hotRun --auto`
- Standard run: `./gradlew :desktopApp:run`
- Package: `./gradlew :desktopApp:packageDistribution`

### iOS
- Open `/iosApp` in Xcode, run from IDE

## Testing

- Android instrumented tests: `./gradlew :shared:testAndroidHostTest`
- JVM/Desktop unit tests: `./gradlew :shared:jvmTest`
- iOS simulator tests: `./gradlew :shared:iosSimulatorArm64Test`
- All platform tests: `./gradlew :shared:test`
- Single test class: `./gradlew :shared:testAndroidHostTest --tests ClassName`

## Architecture

**Modules:**
- `shared/` — Kotlin Multiplatform code compiled for all targets. Contains `commonMain` (shared code), `androidMain`, `jvmMain`, `iosMain` (platform-specific). Structure mirrors `src/{main,test}` layout.
- `androidApp/` — Android-specific app entry point (MainActivity using Compose).
- `desktopApp/` — Desktop/JVM-specific app entry point.
- `iosApp/` — Native Swift iOS entry point with SwiftUI. Imports framework from `shared`.

**Key Dependencies:**
- Compose Multiplatform 1.11.0 (UI framework)
- Kotlin 2.3.21
- Ktor 3.5.0 (HTTP client: okhttp for Android/Desktop, Darwin for iOS)
- Room 2.8.4 + SQLite (persistence)
- Koin 4.2.1 (dependency injection)
- Coil 3.4.0 (image loading)
- Navigation Compose 2.9.8 (routing)

**Android Config:**
- `compileSdk`/`targetSdk` = 36, `minSdk` = 24
- JVM target: 11
- Uses AndroidX and edge-to-edge UI

## Development Notes

- Version catalog at `gradle/libs.versions.toml` — update dependency versions there, not in build files.
- Gradle caching and config cache enabled (`gradle.properties`).
- Platform-specific code via source set suffixes: `androidMain`, `jvmMain`, `iosMain`. Use `expect`/`actual` for multi-platform APIs.
- Tests run platform-specific variants (`androidHostTest`, `jvmTest`, `iosSimulatorArm64Test`). Common logic in `commonTest`.
