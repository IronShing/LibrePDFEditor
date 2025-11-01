# How to Run LibrePDF Editor - Step by Step Guide

## Option A: For Developers (Build from Source)

### Step 1: Install Prerequisites

#### 1.1 Install Android Studio
1. Go to https://developer.android.com/studio
2. Download Android Studio for your operating system
3. Run the installer
4. During setup, make sure to install:
   - Android SDK
   - Android SDK Platform (API 34)
   - Android Virtual Device (for emulator)

#### 1.2 Install Git
- **Windows**: Download from https://git-scm.com/download/win
- **Mac**: Install via Homebrew: `brew install git` or download from website
- **Linux**: `sudo apt install git` (Ubuntu/Debian) or `sudo dnf install git` (Fedora)

---

### Step 2: Clone the Repository

Open Terminal (Mac/Linux) or Command Prompt (Windows):

```bash
# Navigate to where you want to store the project
cd ~/Projects  # or C:\Projects on Windows

# Clone the repository
git clone https://github.com/IronShing/LibrePDFEditor.git

# Enter the project directory
cd LibrePDFEditor

# Switch to the development branch
git checkout claude/android-pdf-editor-011CUgbr33DXpq8EkyATC3jG
```

---

### Step 3: Open Project in Android Studio

1. **Launch Android Studio**
2. Click **"Open"** (or File > Open)
3. Navigate to the `LibrePDFEditor` folder you just cloned
4. Click **"OK"**
5. Wait for Gradle sync to complete (this may take 5-10 minutes the first time)
   - You'll see progress at the bottom of the window
   - Android Studio will download all dependencies

#### If you see errors about Android SDK:
1. Go to **Tools > SDK Manager**
2. Under **SDK Platforms**, check:
   - Android 14.0 (API 34)
   - Android 7.0 (API 24)
3. Under **SDK Tools**, check:
   - Android SDK Build-Tools
   - Android Emulator
   - Android SDK Platform-Tools
4. Click **Apply** and **OK**

---

### Step 4: Set Up Android Device or Emulator

#### Option A: Use a Real Android Device (Recommended)

1. **Enable Developer Options on your phone:**
   - Go to **Settings > About Phone**
   - Tap **Build Number** 7 times
   - You'll see "You are now a developer!"

2. **Enable USB Debugging:**
   - Go to **Settings > Developer Options**
   - Turn on **USB Debugging**

3. **Connect your phone:**
   - Plug your phone into your computer via USB
   - On your phone, allow USB debugging when prompted
   - In Android Studio, you should see your device in the device dropdown

#### Option B: Use Android Emulator

1. In Android Studio, click **Tools > Device Manager**
2. Click **Create Device**
3. Select a phone (e.g., Pixel 6)
4. Click **Next**
5. Select a system image (e.g., API 34, Android 14)
   - Click **Download** if not already installed
6. Click **Next**, then **Finish**
7. Start the emulator by clicking the play button

---

### Step 5: Build and Run the App

#### Method 1: Using Android Studio (Easiest)

1. Make sure your device/emulator is selected in the device dropdown (top toolbar)
2. Click the green **Play button** (▶) in the toolbar
3. Wait for the app to build (first build takes 2-5 minutes)
4. The app will automatically install and launch on your device/emulator

#### Method 2: Using Command Line

```bash
# Make sure you're in the LibrePDFEditor directory
cd LibrePDFEditor

# For Mac/Linux - make gradlew executable
chmod +x gradlew

# Build and install debug version
./gradlew installDebug

# On Windows, use:
# gradlew.bat installDebug
```

The app will be installed on your connected device/emulator.

---

### Step 6: Use the App

1. **Open the app** on your device (if not auto-launched)
2. **Grant permissions** when prompted (storage access)
3. **Open a PDF:**
   - Tap the **floating + button**
   - Select a PDF file from your device
   - The PDF will open in the editor

4. **Try the features:**
   - Swipe to navigate pages
   - Pinch to zoom
   - Use the toolbar at the bottom to access annotation tools
   - Tap the menu (⋮) for more options

---

## Option B: For End Users (Install APK)

### When the app is released on F-Droid:

1. Install **F-Droid** app from https://f-droid.org
2. Open F-Droid
3. Search for "LibrePDF Editor"
4. Tap **Install**
5. Done!

### To install a pre-built APK:

1. Download the APK file
2. On your Android device:
   - Go to **Settings > Security**
   - Enable **Install from Unknown Sources** (or allow your file manager)
3. Open the APK file
4. Tap **Install**
5. Tap **Open** when installation completes

---

## Troubleshooting

### Problem: "Gradle sync failed"
**Solution:**
- Check your internet connection
- Go to **File > Invalidate Caches > Invalidate and Restart**
- Delete `.gradle` folder in project directory and sync again

### Problem: "SDK not found"
**Solution:**
- Open **Tools > SDK Manager**
- Install Android SDK Platform 34 and 24
- Install Android SDK Build-Tools

### Problem: "Device not detected"
**Solution:**
- Make sure USB debugging is enabled
- Try a different USB cable
- On Windows, install device drivers from your phone manufacturer

### Problem: "App crashes on launch"
**Solution:**
- Make sure you're running Android 7.0 (API 24) or higher
- Check Logcat in Android Studio for error messages
- Try uninstalling and reinstalling the app

### Problem: "Cannot open PDF files"
**Solution:**
- Grant storage permissions in Settings > Apps > LibrePDF Editor > Permissions
- Make sure the PDF file is not corrupted

---

## Building Release APK (for distribution)

```bash
# Build release APK (unsigned)
./gradlew assembleRelease

# The APK will be in:
# app/build/outputs/apk/release/app-release-unsigned.apk
```

**Note:** For F-Droid, you don't need to build the APK yourself. F-Droid builds it on their servers.

---

## Quick Command Reference

```bash
# Build debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug

# Build release APK
./gradlew assembleRelease

# Run tests
./gradlew test

# Clean build
./gradlew clean

# See all available tasks
./gradlew tasks
```

---

## System Requirements

**Minimum:**
- Android 7.0 (API 24) or higher
- 100 MB free storage
- 2 GB RAM

**Recommended:**
- Android 10 (API 29) or higher
- 200 MB free storage
- 4 GB RAM

---

## Need Help?

- **Issues**: https://github.com/IronShing/LibrePDFEditor/issues
- **Documentation**: See README.md in the project
- **Contributing**: See CONTRIBUTING.md

---

## Video Tutorial (Coming Soon)

We'll be adding video tutorials showing:
- Setting up the development environment
- Building and running the app
- Using all the PDF editing features

---

**Happy PDF Editing!** 🎉
