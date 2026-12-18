# NEXTGEN Android Game Client — Milestone 1

**Project:** NEXTGEN ROLEPLAY  
**Version:** 0.1.0  
**Language:** English  
**Target test device:** Samsung Galaxy A04e  
**Package:** `com.nextgen.roleplay`

## What this milestone contains

- Native Android Studio/Kotlin project.
- NEXTGEN-branded Android app shell.
- English interface.
- Server address and port fields.
- Explicit game-engine integration status.
- A placeholder integration check that does not falsely claim to connect.

## What it does NOT contain yet

- GTA: San Andreas game engine or proprietary game assets.
- MTA networking implementation.
- Login backend or account database.
- A working multiplayer connection.
- PC crossplay verification.

This is an app foundation, not a playable GTA client.

## Build

1. Install Android Studio (current stable) and Android SDK Platform 35.
2. Open this folder in Android Studio.
3. Allow Gradle sync to finish.
4. Connect an Android device with USB debugging enabled, or use an emulator.
5. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
6. Install the generated debug APK on the test device.

The project uses Android Gradle Plugin 8.7.3 and Kotlin 2.0.21. Android Studio may offer a compatible Gradle JDK; use JDK 17.

## Samsung Galaxy A04e test

The A04e is the first UI test target. Before selecting an engine build, verify the exact device ABI (arm64-v8a vs armeabi-v7a), available storage, Android version, and memory. The game engine may have higher requirements than this shell.

## Existing-client integration decision

Two publicly documented directions have different trade-offs:

- **MobileSA** advertises compatibility with MTA:SA 1.6 servers and Android/PC play, but its public project page describes the client as a distributed app rather than an open source codebase. Do not copy, repackage, modify, or redistribute its APK/assets without permission.
- **MTA Neon Android** publishes source code, but its own release notes describe an alpha and require a legally owned GTA San Andreas Mobile 2.10 ARM64 installation. Its protocol/architecture is not automatically interchangeable with every standard MTA:SA 1.6 server.

Therefore, this source project intentionally keeps the game-engine adapter separate. The next milestone requires choosing a client whose licence permits the integration and proving an Android-to-PC connection to the same test server.

## Planned integration boundary

Create a separate module such as `:gameclient` only after the selected engine's licence and integration API are confirmed. The adapter should expose:
- `isAvailable()`
- `getClientVersion()`
- `connect(host, port, nickname)`
- `disconnect()`

Do not embed proprietary game libraries or game assets in this repository.

## Project structure

```text
NEXTGEN_Android_Client/
  settings.gradle.kts
  build.gradle.kts
  gradle.properties
  app/
    build.gradle.kts
    src/main/
      AndroidManifest.xml
      java/com/nextgen/roleplay/MainActivity.kt
```
