# AR Drill Placement App 🏃‍♂️📱

An Android application built with Kotlin that allows users to select training drills and place virtual markers in an augmented reality-like environment using their device's camera.

## 📱 Features

### Drill Selection
- Browse a curated list of training exercises
- View detailed information for each drill including descriptions and tips
- Three pre-loaded drill types:
  - **Basic Drill Practice** (Green markers)
  - **Advanced Precision Drill** (Red markers)
  - **Speed & Agility Drill** (Blue markers)

### AR-like Marker Placement
- Live camera preview using CameraX
- Tap-to-place colored markers on the camera view
- One marker at a time (previous markers are automatically removed)
- Smooth scaling animations when placing markers
- Color-coded markers based on drill type

### User Interface
- Material Design components for modern, intuitive UI
- Card-based drill selection with images and descriptions
- Full-screen camera experience with overlay instructions
- Responsive navigation between screens

## 🛠 Technical Stack

### Core Technologies
- **Language**: Kotlin
- **Platform**: Android (API 24+)
- **Architecture**: MVVM with Activities
- **UI Framework**: Android Views with Material Design

### Key Libraries
- **CameraX**: Modern camera API for preview and capture
- **AndroidX**: Latest Android support libraries
- **Material Components**: Google's Material Design implementation
- **Parcelize**: Data serialization for activity transitions

### Dependencies
```kotlin
// Camera functionality
implementation("androidx.camera:camera-core:1.3.1")
implementation("androidx.camera:camera-camera2:1.3.1")
implementation("androidx.camera:camera-lifecycle:1.3.1")
implementation("androidx.camera:camera-view:1.3.1")

// UI Components
implementation("androidx.recyclerview:recyclerview:1.3.2")
implementation("androidx.cardview:cardview:1.0.0")
implementation("com.google.android.material:material:1.11.0")
```

## 🏗 Project Structure

```
app/
├── src/main/
│   ├── java/com/example/arapp/
│   │   ├── Drill.kt                    # Data model for drill exercises
│   │   ├── DrillSelectionActivity.kt   # Main drill list screen
│   │   ├── DrillAdapter.kt            # RecyclerView adapter
│   │   ├── DrillDetailActivity.kt     # Drill information screen
│   │   └── ARActivity.kt              # Camera view with marker placement
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_drill_selection.xml
│   │   │   ├── activity_drill_detail.xml
│   │   │   ├── activity_ar.xml
│   │   │   └── item_drill.xml
│   │   ├── values/
│   │   │   ├── colors.xml
│   │   │   ├── strings.xml
│   │   │   └── themes.xml
│   │   └── mipmap-*/               # App icons for different densities
│   └── AndroidManifest.xml
├── build.gradle.kts
└── proguard-rules.pro
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK API 24 or higher
- Device with camera support
- Gradle 7.0+

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd ARapp
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the project folder

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run on device**
   - Connect an Android device or start an emulator
   - Click the "Run" button in Android Studio

### Permissions
The app requires camera permission to function properly. The permission is requested at runtime when launching the AR mode.

## 📖 Usage

### Step 1: Select a Drill
- Launch the app to see the drill selection screen
- Browse through available training exercises
- Tap on a drill to view more details

### Step 2: View Drill Details
- Read the drill description and training tips
- Tap "Start AR Drill" to proceed to marker placement

### Step 3: Place Markers
- Grant camera permission when prompted
- Point your device at the area where you want to place the drill
- Tap anywhere on the screen to place a colored marker
- The marker color corresponds to the selected drill type
- Tap elsewhere to move the marker to a new location

## 🎨 Design Decisions

### Simplified AR Approach
Originally designed to use Google's ARCore for true augmented reality, the app was simplified to use CameraX with 2D overlays due to:
- Dependency conflicts with ARCore libraries
- Better compatibility across devices
- Reduced complexity while maintaining user experience

### Color-Coded System
- **Green**: Basic/beginner-level drills
- **Red**: Advanced/expert-level drills
- **Blue**: Speed and agility focused drills
- **Gray**: Default/unspecified drill types

## 🔧 Configuration

### Minimum Requirements
- **API Level**: 24 (Android 7.0)
- **Target SDK**: 36
- **Compile SDK**: 36
- **Camera**: Required for AR functionality

### Build Configuration
```kotlin
android {
    compileSdk = 36
    defaultConfig {
        minSdk = 24
        targetSdk = 36
    }
}
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 Future Enhancements

- [ ] True ARCore integration for 3D object placement
- [ ] Custom drill creation and editing
- [ ] Export drill layouts and configurations
- [ ] Multi-marker support for complex drill setups
- [ ] Social sharing of drill configurations
- [ ] Timer and stopwatch integration
- [ ] Performance analytics and tracking

## 🐛 Known Issues

- Camera preview may lag on older devices
- Markers are 2D overlays, not true 3D AR objects
- Limited to one marker at a time

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👥 Authors

- **Developer** - Initial work and implementation

## 🙏 Acknowledgments

- Google's CameraX team for excellent camera APIs
- Material Design team for UI components
- Android development community for guidance and best practices

---

**Built with ❤️ using Kotlin and Android Studio**
