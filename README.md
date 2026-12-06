# 💳 VaultPay: Secure Personal Expense & Receipt Scanner

VaultPay is a cross-platform Kotlin Multiplatform (KMP) app designed as a comprehensive reference implementation covering advanced KMP patterns, hardware integration, modular architecture, data encryption, reactive state flows, and multiplatform Compose UI.

---

## 🚀 Key Feature Integrations & Architecture Checklist

VaultPay integrates all 13 core Kotlin Multiplatform requirements:

| # | Feature / Tech | Purpose & Implementation Guide |
|---|---|---|
| 1 | **Dependency Injection** | **Koin** for compile-time/runtime DI across common and platform-specific modules (`koin-core`, `koin-compose`). |
| 2 | **Multi-Module Architecture** | Modularization into `:core:network`, `:core:storage`, `:core:designsystem`, `:feature:auth`, `:feature:dashboard`, and `:feature:scanner`. |
| 3 | **GET & POST Requests** | **Ktor Client** for fetching exchange rates (**GET**) and posting receipt metadata (**POST**). |
| 4 | **Local Storage (No Database)** | **DataStore (Preferences)** & key-value file storage instead of Room/SQLDelight database for app configuration. |
| 5 | **Data Encryption** | **EncryptedSharedPreferences** (Android) and **Keychain** (iOS) to encrypt API keys, tokens, and PIN vault data. |
| 6 | **Hardware Access** | Access native device **Camera** (receipt capture) and **Biometrics** (Fingerprint / FaceID unlock). |
| 7 | **Screen Navigation** | **Compose Navigation** / **Voyager** for type-safe screen transitions across features. |
| 8 | **Maintain Res** | Centralized drawables, icons, vectors, and font assets using **Compose Multiplatform Resources** (`Res.drawable`). |
| 9 | **Localization** | Multi-language strings (`Res.string`) supporting English, Spanish, French, etc., dynamically matching system locale. |
| 10 | **Image Rendering** | **Coil 3 for KMP** (`io.coil-kt.coil3`) for network avatar loading and receipt thumbnail caching. |
| 11 | **Expected / Actual Concept** | Platform-agnostic interfaces in `commonMain` with target implementations in `androidMain` and `iosMain` for hardware & security. |
| 12 | **Serialization** | **`kotlinx.serialization`** (`@Serializable`) for JSON DTO parsing and preference payload encoding. |
| 13 | **Flows (`Flow`, `StateFlow`, `SharedFlow`)** | ViewModels expose `StateFlow` for UI state, `SharedFlow` for single-event side effects, and `Flow` for reactive storage feeds. |

---

## 🏗️ Module Blueprint

```text
VaultPay
 ├── androidApp/                     # Android application entry point & Manifest
 ├── iosApp/                         # iOS Xcode application entry point
 ├── core/
 │    ├── model/                     # Shared domain models & @Serializable DTOs
 │    ├── network/                   # Ktor HTTP client, engine setup & Auth interceptors
 │    ├── storage/                   # Encrypted Key-Value store & DataStore preferences
 │    ├── hardware/                  # Expect/Actual bridges for Camera & Biometric Auth
 │    └── designsystem/              # Compose UI theme, Res drawables, localized strings
 └── feature/
      ├── auth/                      # Biometric & PIN authentication screen
      ├── dashboard/                 # Expense list, exchange rate ticker (GET request)
      └── scanner/                   # Camera preview & receipt upload (POST request)
```

---

## 🛠️ Step-by-Step Feature Implementation Guide

### Step 1: Core Domain Models & Serialization (`:core:model`)
* Define `@Serializable` data classes for `Expense`, `ReceiptPayload`, `ExchangeRateResponse`, and `UserProfile`.

### Step 2: Ktor Network Module (`:core:network`)
* Configure `HttpClient` with `ContentNegotiation`, `kotlinx.serialization`, logging, and default headers.
* Implement `ExchangeRateApi` (**GET**) and `ReceiptApi` (**POST**).

### Step 3: Local Storage & Encryption (`:core:storage`)
* Configure `PreferencesDataStore` for non-sensitive key-value settings.
* Implement `expect interface SecureVault` to wrap Android `EncryptedSharedPreferences` and iOS `Keychain`.

### Step 4: Hardware Access & Expect/Actual (`:core:hardware`)
* Declare `expect class CameraLauncher` for native photo capture.
* Declare `expect class BiometricPromptLauncher` for FaceID / Fingerprint auth.

### Step 5: Dependency Injection (`:core:di`)
* Define Koin modules (`networkModule`, `storageModule`, `viewModelModule`, `platformModule`).
* Initialize Koin on Android (`startKoin`) and iOS (`KoinKt.doInitKoin()`).

### Step 6: Navigation & UI Features (`:feature:*`)
* Build `ExpenseViewModel` with `StateFlow<ExpenseState>` and `SharedFlow<ExpenseEvent>`.
* Construct composables using Compose Multiplatform Resources (`Res.string.app_title`, `Res.drawable.ic_camera`).
* Use **Coil 3** for receipt thumbnail rendering.

---

## 🏃 Running the Project

### Android
```bash
./gradlew :androidApp:assembleDebug
```

### iOS
Open `iosApp/iosApp.xcodeproj` in Xcode and select your iOS simulator or connected device.

---

## 🧪 Testing
```bash
# Common unit tests
./gradlew :shared:testAndroidHostTest

# iOS simulator tests
./gradlew :shared:iosSimulatorArm64Test
```
