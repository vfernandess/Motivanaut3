# Motivanaut

An Android app that displays motivational quotes with Unsplash photo backgrounds and lets users share them directly to WhatsApp, Instagram Stories, and TikTok.

![Min SDK](https://img.shields.io/badge/min%20SDK-26-blue) ![Kotlin](https://img.shields.io/badge/Kotlin-2.2-purple) ![Compose](https://img.shields.io/badge/Jetpack%20Compose-2025.05-brightgreen)

---

## Features

- Motivational quotes with Unsplash photo backgrounds
- Random deck of 6 quotes per session with crossfade animation
- Share to WhatsApp, Instagram Stories, and TikTok
- Encrypted local database (SQLCipher)
- Spring-animated checkmark on successful share

---

## Architecture

Motivanaut uses **FUSE MVI** — a custom unidirectional data flow pattern:

```
UI → Command → Interactor → Effect → Reducer → State → UI
                    ↓
              SideEffect  (one-shot events, e.g. navigation, share trigger)
```

[FUSE_ARCH.png]

| Layer | Responsibility |
|-------|---------------|
| `core/arch` | `Reducer`, `Interactor`, `SideEffectViewModel` base classes |
| `core/designsystem` | Material3 theme, brand colors, typography tokens |
| `data` | Room DB, Ktor network client, repository implementations |
| `domain` | Models, repository interfaces, use cases |
| `feature/quote` | FUSE presentation layer + Compose UI |

---

## Tech Stack

| Area | Library |
|------|---------|
| UI | Jetpack Compose, Material3 |
| Architecture | FUSE MVI (custom) |
| DI | Hilt |
| Local DB | Room + SQLCipher |
| Network | Ktor |
| Image loading | Coil |
| Secrets | NDK/CMake (JNI, XOR-obfuscated) |
| Social sharing | Facebook Share SDK, TikTok Open SDK |

---

## Project Structure

```
com.voidx.motivanaut/
├── core/
│   ├── arch/           # FUSE MVI base classes
│   └── designsystem/   # Material3 theme, colors, typography
├── data/
│   ├── local/          # Room DB, DAO, entities
│   ├── remote/         # Ktor client, Unsplash API
│   └── repository/     # Repository implementations
├── domain/
│   ├── model/          # Quote, UnsplashImage
│   ├── repository/     # Interfaces
│   └── usecase/        # GetRandomQuotes, GetBackgroundImages, ...
├── di/                 # Hilt modules
├── feature/
│   └── quote/
│       ├── presentation/   # State, Command, Effect, Reducer, ViewModel
│       ├── business/       # Interactors, PrepareShareImageUseCase
│       └── ui/             # QuoteScreen, ShareHelper, components
└── navigation/         # AppNavigation, typed routes
```

---

## Setup

### Prerequisites

- Android Studio with NDK and CMake installed
- Python

---

### Step 1 — Create `.env`

Copy `.env.example` to `.env` at the project root and fill in your credentials:

```
UNSPLASH_API_KEY=<your Unsplash access key>
SQLCIPHER_PASSPHRASE=<your passphrase>
```

### Step 2 — Generate NDK secrets

```bash
python3 scripts/generate_secrets.py
```

Reads `.env`, XOR-obfuscates each secret using a deterministic LCG mask, and writes `app/src/main/cpp/secrets.cpp`. CMake compiles this file into the `motivanaut` shared library — **the build will fail if it doesn't exist**.