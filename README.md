# InnerPoise - Mindfulness Quote App

A focused mindfulness Android application that displays motivational quotes in a beautiful full-screen carousel format. InnerPoise helps users maintain emotional balance and mental clarity through carefully curated quotes.

## Features

### Core Features ✨

- **Full-Screen Quote Carousel**: Swipeable horizontal pager with smooth Material 3 animations
- **15 Curated Quotes**: Mindfulness and emotional balance focused quotes
- **Favorites System**: Save your favorite quotes with a simple tap
- **Random Shuffle**: Shuffle quotes on app launch or manually with the refresh button
- **Auto-Advance**: Optional automatic quote rotation with configurable intervals (15s, 30s, 60s)
- **Shake to Refresh**: Shake your device to shuffle quotes (can be disabled)
- **Haptic Feedback**: Subtle vibration on interactions (configurable)
- **Settings Screen**: Customize your experience with theme, font size, and behavior options
- **Material 3 Design**: Modern, clean UI with dynamic color theming
- **Dark Mode Support**: Seamlessly switches between light and dark themes

## Technical Stack 🛠️

- **Language**: Kotlin
- **Architecture**: MVVM with Clean Architecture principles
- **UI Framework**: Jetpack Compose with Material 3
- **Dependency Injection**: Hilt/Dagger
- **Database**: Room for local storage
- **Async Operations**: Kotlin Coroutines & Flow
- **Navigation**: Navigation Compose
- **Preferences**: DataStore Preferences
- **Minimum SDK**: 32 (Android 12+)
- **Target SDK**: 36

## Architecture Overview 🏗️

The app follows Clean Architecture principles with clear separation of concerns:

```
app/
├── data/
│   ├── local/          # Room database, DAOs
│   ├── preferences/    # DataStore preferences
│   └── repository/     # Repository implementations
├── domain/
│   ├── model/          # Entities (Quote)
│   └── repository/     # Repository interfaces
├── presentation/
│   ├── quotes/         # Main carousel screen
│   ├── favorites/      # Favorites screen
│   ├── settings/       # Settings screen
│   └── navigation/     # Navigation setup
├── di/                 # Dependency injection modules
└── ui/theme/           # Material 3 theming
```

### Key Components

- **Quote Entity**: Room entity with favorite status and display order
- **QuoteRepository**: Interface for data operations
- **QuoteRepositoryImpl**: Implementation using Room DAO
- **PreferencesManager**: DataStore-based settings management
- **ViewModels**: Separate ViewModels for each screen with StateFlow
- **Composable Screens**: Modern Jetpack Compose UI

## Setup Instructions 🚀

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 11 or later
- Android SDK 32 or higher

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/innerpoise.git
   cd innerpoise
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the project directory and select it

3. **Sync Gradle**
   - Android Studio will automatically detect the Gradle files
   - Click "Sync Now" if prompted
   - Wait for Gradle sync to complete

4. **Build the project**
   ```bash
   ./gradlew build
   ```

5. **Run on emulator or device**
   - Connect an Android device or start an emulator
   - Click the "Run" button in Android Studio
   - Select your target device

### Configuration

No additional configuration is required. The app uses:
- Room database (automatically created on first launch)
- DataStore preferences (automatically initialized)
- All dependencies are managed via Gradle version catalog

## Usage Guide 📱

### Main Screen (Quote Carousel)

- **Swipe**: Horizontally to navigate between quotes
- **Heart Icon**: Tap to favorite/unfavorite the current quote
- **Refresh Icon**: Shuffle all quotes randomly
- **Favorites Icon**: Navigate to your saved quotes
- **Settings Icon**: Open settings menu
- **Shake Device**: Shuffle quotes (if enabled in settings)
- **Page Indicators**: Dots at the bottom show current position

### Favorites Screen

- View all your favorited quotes in a scrollable list
- Tap the heart icon on any quote to unfavorite it
- Empty state displayed when no favorites exist

### Settings Screen

**Quote Display**
- Auto-Advance: Enable/disable automatic quote rotation
- Auto-Advance Interval: Choose 15s, 30s, or 60s

**Appearance**
- Theme: System, Light, or Dark mode
- Font Size: Small, Medium, or Large

**Interaction**
- Haptic Feedback: Enable/disable vibration
- Shake to Refresh: Enable/disable shake detection

## Included Quotes 💭

1. "Stay in control, not in emotion."
2. "Discipline over desire."
3. "Eyes on goals, not distractions."
4. "Peace is priority."
5. "You owe calmness to your family."
6. "Let go. What's meant for you will stay."
7. "Not every spark deserves a flame."
8. "Not my energy today."
9. "Silence is power."
10. "Don't feed the thought."
11. "Breathe. Detach. Refocus."
12. "Temporary feelings don't deserve permanent damage."
13. "Nothing is worth your peace."
14. "Calm > Chaos."
15. "Protect your mind — quietly."

## Dependencies 📦

### Core Libraries
- AndroidX Core KTX
- AndroidX Lifecycle Runtime KTX
- AndroidX Activity Compose

### Jetpack Compose
- Compose BOM 2024.09.00
- Material 3
- Material Icons Extended
- Navigation Compose

### Dependency Injection
- Hilt 2.52
- Hilt Navigation Compose

### Database
- Room 2.6.1 (Runtime, KTX, Compiler)

### Preferences
- DataStore Preferences 1.1.1

### Coroutines
- Kotlinx Coroutines Android & Core

## Building for Release 🚢

1. **Update version in build.gradle.kts**
   ```kotlin
   versionCode = 2
   versionName = "1.1"
   ```

2. **Generate a signed APK**
   - In Android Studio: Build → Generate Signed Bundle/APK
   - Follow the wizard to create or use an existing keystore
   - Select "Release" build variant
   - Generate the signed APK

3. **Enable ProGuard** (already configured)
   ```kotlin
   buildTypes {
       release {
           isMinifyEnabled = true
           proguardFiles(...)
       }
   }
   ```

## Code Quality 📝

The codebase follows:
- Kotlin coding conventions
- SOLID principles
- Clean Architecture guidelines
- Material Design 3 guidelines
- KDoc comments for public APIs
- Proper error handling
- Lifecycle awareness
- State hoisting in Composables

## Future Enhancements 🔮

Potential features for future versions:
- Home screen widget showing quote of the day
- Breathing exercise timer
- Simple mood tracker
- Quote categories
- Custom quote addition
- Export/share quotes
- Quote notifications
- Advanced animations

## Troubleshooting 🔧

### Build Issues
- **Gradle sync fails**: Update Android Studio to the latest version
- **KSP errors**: Clean and rebuild the project (`./gradlew clean build`)
- **Room schema errors**: Delete the app from device/emulator and reinstall

### Runtime Issues
- **Shake not working**: Ensure permissions are granted and feature is enabled in settings
- **Haptic feedback not working**: Check device settings for vibration permissions
- **Theme not changing**: Force close and restart the app

## License 📄

This project is available for personal and educational use.

## Contributing 🤝

Contributions are welcome! Please feel free to submit a Pull Request.

## Contact 📧

For questions or support, please open an issue in the repository.

---

**Built with ❤️ using Jetpack Compose and Material 3**

