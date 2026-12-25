# 📱 Android Feature Showcase

A modern Android demonstration application built entirely with **Kotlin** and **Jetpack Compose (Material 3)**. This project showcases essential native Android device capabilities, UI components, permission workflows, hardware interop, and type-safe navigation.

---

## ✨ Features & Capabilities

### 🎨 Material 3 UI & Feedback
* **UI Components**: Interactive Material 3 controls including Switches, Checkboxes, Radio Buttons, Sliders, Date Pickers, and Tooltips.
* **Feedback & Dialogs**: Floating `Snackbar` alerts with action callbacks, modal `AlertDialog` popups, and progress loading indicators (`LinearProgressIndicator`, `CircularProgressIndicator`).
* **Dynamic Dark Mode**: Real-time runtime theme switching between Light and Dark Material 3 color schemes.
* **Search & Filter**: Real-time keyword search and category chip filtering over list collections.

### 🔌 Native Hardware & System Integration
* **🔐 Biometric Authentication**: Hardware availability checks and fingerprint authentication using AndroidX `BiometricPrompt`.
* **📍 Device Location**: Fetching real-time GPS coordinates (Latitude, Longitude, Accuracy, Altitude) via Google Play Services Fused Location Provider.
* **📷 Camera**: Runtime camera permission handling, live viewfinder UI, and quick photo capture.
* **🖼️ Photo Picker**: Single and multi-photo gallery selection using Android Photo Picker (`ActivityResultContracts.PickMultipleVisualMedia`) paired with **Coil** for efficient async image loading and memory caching.
* **🗺️ Google Maps**: Interactive Google Map integration with camera position state and pin markers via Google Maps Compose SDK.
* **🛡️ Runtime Permissions**: Clean permission request flows for single and multiple permissions (Camera, Fine/Coarse Location, Notifications) with fallback to App System Settings.
* **🔔 System Notifications**: Checking and requesting Android 13+ `POST_NOTIFICATIONS` runtime permission.
* **📞 Phone Dialer**: Triggering implicit intents (`ACTION_DIAL`) to launch the native system Phone app.
* **📤 Share Intent**: System share sheet integration (`ACTION_SEND`) for sharing text/URLs or subject lines to external apps (Telegram, WhatsApp, Mail) and clipboard copying.

---

## 🛠️ Tech Stack & Dependencies

| Category | Technology / Library | Version / Details |
| :--- | :--- | :--- |
| **Language** | Kotlin | `2.2.10` |
| **UI Framework** | Jetpack Compose (Material 3) | Compose BOM `2026.02.01` |
| **Navigation** | Jetpack Navigation Compose | `2.8.8` (Type-safe with `kotlinx.serialization`) |
| **Serialization** | Kotlinx Serialization | `1.8.0` |
| **Image Loading** | Coil Compose | `2.7.0` |
| **Maps** | Google Maps Compose SDK | `6.4.1` |
| **Location** | Google Play Services Location | `21.4.0` |
| **Biometrics** | AndroidX Biometric | `1.1.0` |
| **Build System** | AGP (Android Gradle Plugin) | `9.5.3` |
| **Minification** | R8 / ProGuard | Enabled (`isMinifyEnabled = true`, `isShrinkResources = true`) |

---

## 📂 Project Structure

```text
kh.com.pengsong.androidfeature/
├── MainActivity.kt                # Application entry point (FragmentActivity)
├── components/                    # Reusable UI elements
│   ├── CustomTopBar.kt            # Global top app bar
│   └── ComponentCard.kt           # Card containers
├── model/                         # Data models & target Enums
│   └── FeatureItem.kt             # Home feature menu definitions
├── navigation/                    # Navigation graph & routes
│   ├── AppNavigation.kt           # NavHost, Bottom NavigationBar, & feature route handlers
│   └── AppRoute.kt                # Type-safe @Serializable route definitions
├── screens/                       # Screen composables
│   ├── HomeScreen.kt              # Main menu dashboard & search/filter chips
│   ├── ComponentsScreen.kt        # Material 3 UI widgets
│   ├── FeedbackScreen.kt          # Dialogs, Snackbars, and progress loaders
│   ├── SettingsScreen.kt          # Preferences & About section
│   ├── BiometricScreen.kt         # Fingerprint biometric authentication
│   ├── CameraScreen.kt            # Native camera preview & permissions
│   ├── CameraGalleryScreen.kt     # Photo capture & single gallery picker
│   ├── DarkModeScreen.kt          # Dynamic light/dark theme toggle
│   ├── GoogleMapScreen.kt         # Interactive Google Maps integration
│   ├── LocationScreen.kt          # GPS Fused Location coordinate fetcher
│   ├── NotificationScreen.kt      # Android 13+ Notification permission request
│   ├── PhoneDialerScreen.kt       # Implicit dialer intent
│   ├── PhotoPickerScreen.kt       # Multi-image picker grid with Coil AsyncImage
│   ├── RuntimePermissionScreen.kt # Comprehensive runtime permission management
│   ├── SearchFilterScreen.kt      # Search and category filter list screen
│   └── ShareIntentScreen.kt       # Android Share Sheet and clipboard operations
└── ui/theme/                      # Material 3 Styling
    ├── Color.kt                   # Brand color palette definitions
    ├── Theme.kt                   # Light & Dark MaterialColorScheme setup
    └── Type.kt                    # Typography configurations
```

---

## 🚀 How to Build & Run

### Prerequisites
* **Android Studio**: Ladybug (2024.2) or newer.
* **JDK**: Version 11 or higher.
* **Android SDK**: `compileSdk = 37`, `minSdk = 24`.

### Setup Instructions

1. **Clone the Repository**:
   ```bash
   git clone <repository-url>
   cd AndroidFeature
   ```

2. **Configure Google Maps API Key** *(Optional for Google Map screen)*:
   Add your Google Maps API key into `local.properties` in the root folder:
   ```properties
   MAPS_API_KEY=your_actual_google_maps_api_key_here
   ```

3. **Build the Project**:
   Run the debug build via Gradle:
   ```bash
   ./gradlew assembleDebug
   ```

4. **Run on Device or Emulator**:
   Deploy directly from Android Studio or run via ADB:
   ```bash
   ./gradlew installDebug
   ```
