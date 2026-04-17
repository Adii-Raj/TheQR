# TheQR - QR Code Scanner & Generator 📱

A functional, user-friendly QR code scanning and generation app for Android built with Kotlin and Jetpack Compose.

This repository serves as a working prototype and a learning mini-project. It is not focused on flashy animations, but rather on providing a solid, functional foundation for QR code operations without unnecessary complexity. Feel free to use this code as a starting point for your own apps!

## 🤔 The "What" and "Why"
**What is this?**
This is a custom QR code application designed to demonstrate QR scanning and generation functionality on Android using modern UI paradigms and best practices.

**Why build this?**
Many existing QR code apps come bloated with ads or unnecessary features. I needed a clean, lightweight solution that could seamlessly integrate into a larger project I'm working on. By building this from scratch with Jetpack Compose, I gained hands-on experience with camera integration, state management, and modern Android architecture patterns.

## 🛠️ Tech Stack & Architecture
* **Language:** Kotlin
* **UI:** Jetpack Compose
* **Camera:** CameraX (for real-time QR scanning)
* **QR Processing:** ZXing or ML Kit Vision (for QR code detection & generation)
* **Architecture:** MVVM (ViewModel, StateFlow, Coroutines)
* **Permissions:** Runtime camera and storage permissions
* **Local Storage:** Room Database for QR history (optional)

> **A Note on the Architecture:** I am currently in the process of learning Android development and Jetpack Compose. Because I am focusing heavily on mastering the core concepts of UI state management and camera integration, I intentionally avoided using Dependency Injection (like Hilt/Dagger) in this prototype to keep the architecture simple and easy to understand. This makes the code more accessible for learning purposes while maintaining clean separation of concerns.

## 🚀 How It Works

### QR Code Scanning
1. **Camera Integration:** The app uses CameraX to access the device camera and preview frames in real-time.
2. **Frame Processing:** Each camera frame is processed by the QR detection engine to identify QR codes.
3. **Result Handling:** When a QR code is detected, the encoded data is extracted and displayed to the user.
4. **History Storage:** Scanned QR codes are automatically stored in the app's local history for quick access.

### QR Code Generation
1. **Text Input:** Users can enter any text, URL, or data they want to encode.
2. **QR Encoding:** The input is encoded into a QR code using ZXing or ML Kit Vision.
3. **Display & Share:** The generated QR code is displayed on screen with options to save or share it.
4. **Format Support:** Supports URLs, WiFi credentials, contact information, and plain text.

### State Management
The ViewModel manages:
- Camera state (running, paused, stopped)
- Scanning results and history
- Generated QR codes
- UI-related states (loading, error, success)

StateFlow exposes these states to Compose UI, ensuring reactive updates and proper lifecycle handling.

## 📋 Features
- ✅ Real-time QR code scanning via device camera
- ✅ Generate QR codes from text or URLs
- ✅ View scanning history
- ✅ Share scanned/generated QR codes
- ✅ Copy QR code data to clipboard
- ✅ Clean, intuitive Compose UI
- ✅ Offline functionality (no internet required)
- ✅ Support for multiple QR formats

## Screenshot:
<p align="center">
  <img src="Screenshot/scanner.jpeg" width="30%" alt="QR Scanner View" />
  &nbsp;&nbsp;
  <img src="Screenshot/generator.jpeg" width="30%" alt="QR Generator" />
  &nbsp;&nbsp;
  <img src="Screenshot/history.jpeg" width="30%" alt="QR History" />
</p>

## 💻 Setup & Installation

### Prerequisites
- Android Studio (latest version recommended)
- Minimum Android SDK: API 24 (Android 7.0)
- Target Android SDK: API 34 or higher
- Kotlin 1.8+

### Steps
1. Clone this repository:
   ```bash
   git clone https://github.com/Adii-Raj/TheQR.git
   cd TheQR
