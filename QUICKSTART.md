# 🚀 Quick Start Guide

## The Fastest Way to Run LibrePDF Editor

### For Complete Beginners (5 Simple Steps)

```
┌─────────────────────────────────────────────────────────────┐
│  Step 1: Install Android Studio                             │
│  ↓  Download from developer.android.com/studio              │
│  ↓  Run installer, accept defaults                          │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│  Step 2: Get the Code                                        │
│  ↓  Open Terminal/Command Prompt                            │
│  ↓  git clone https://github.com/IronShing/LibrePDFEditor   │
│  ↓  cd LibrePDFEditor                                        │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│  Step 3: Open in Android Studio                             │
│  ↓  Launch Android Studio                                   │
│  ↓  Click "Open"                                             │
│  ↓  Select the LibrePDFEditor folder                        │
│  ↓  Wait for Gradle sync (5-10 minutes)                     │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│  Step 4: Set Up Device                                       │
│  ↓  OPTION A: Real Phone                                    │
│  │    • Settings > About > Tap Build Number 7 times         │
│  │    • Settings > Developer Options > USB Debugging ON     │
│  │    • Connect phone via USB                               │
│  ↓  OPTION B: Emulator                                      │
│      • Tools > Device Manager > Create Device               │
│      • Select Pixel 6, API 34                               │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│  Step 5: Run!                                                │
│  ↓  Click the green Play button ▶ in Android Studio         │
│  ↓  Wait for build to complete                              │
│  ↓  App opens automatically!                                │
└─────────────────────────────────────────────────────────────┘
```

---

## ⚡ Super Quick Commands

If you already have Android Studio and an Android device:

```bash
# 1. Clone
git clone https://github.com/IronShing/LibrePDFEditor.git
cd LibrePDFEditor

# 2. Build and install (with device connected)
./gradlew installDebug

# That's it! App is installed and ready to use.
```

---

## 📱 I Just Want to Use the App

### Wait for F-Droid Release (Easiest)
1. Install F-Droid app from https://f-droid.org
2. Search "LibrePDF Editor"
3. Tap Install
4. Done! ✅

### Or Build Your Own APK

**Requirements:** Just Android Studio

```bash
# Clone the code
git clone https://github.com/IronShing/LibrePDFEditor.git
cd LibrePDFEditor

# Open in Android Studio
# Click Build > Build Bundle(s) / APK(s) > Build APK(s)
# APK will be in: app/build/outputs/apk/debug/

# Transfer APK to your phone and install
```

---

## 🎯 What You'll See When It Runs

```
┌────────────────────────────────┐
│  LibrePDF Editor               │  ← Home Screen
│  ┌──────────────────────────┐  │
│  │  📄 Welcome!             │  │
│  │  Free PDF Editor         │  │
│  └──────────────────────────┘  │
│                                │
│  Quick Actions:                │
│  ┌───────────┐  ┌───────────┐ │
│  │ 📂 Open   │  │ ➕ Create │ │  ← Tap to open PDF
│  └───────────┘  └───────────┘ │
│                                │
│           [⚙ Settings]         │
└────────────────────────────────┘

After opening a PDF:

┌────────────────────────────────┐
│ ← 🔍 📄 💾 ⋮                   │  ← Top toolbar
├────────────────────────────────┤
│                                │
│     [PDF Content Here]         │  ← Your PDF
│     Page 1 of 10               │
│                                │
├────────────────────────────────┤
│ Select | ✏️ | 🎨 | T | 🖼️ ... │  ← Editing tools
└────────────────────────────────┘
```

---

## 🆘 Having Issues?

### "I don't have Git"
**Download:** https://git-scm.com/downloads
Or download the ZIP from GitHub instead of cloning

### "Gradle sync failed"
**Fix:** File > Invalidate Caches > Restart

### "My device isn't detected"
**Fix:**
- Enable USB Debugging on phone
- Try different USB cable
- Install phone drivers (Windows)

### "App won't install"
**Fix:**
- Enable "Install from Unknown Sources"
- Make sure Android 7.0+ (check Settings > About)

### "Can't open PDF files"
**Fix:** Grant storage permission in app settings

---

## 💡 Pro Tips

1. **First time?** Building takes 5-10 minutes. Be patient!
2. **Faster builds:** Use a real device instead of emulator
3. **Testing:** Try with small PDF files first
4. **Storage:** Keep 2-3 GB free space for Android Studio

---

## 🎬 Video Walkthroughs

**Coming Soon!** We'll add video tutorials for:
- [ ] Complete setup from scratch
- [ ] Building your first APK
- [ ] Using all editing features

---

## ✅ Checklist Before You Start

- [ ] 8 GB RAM on your computer (minimum)
- [ ] 10 GB free disk space
- [ ] Stable internet connection (for first-time setup)
- [ ] Android phone OR willing to use emulator
- [ ] 30 minutes of time for initial setup

---

## 📞 Still Stuck?

1. Check **INSTALLATION.md** for detailed guide
2. Search existing issues: https://github.com/IronShing/LibrePDFEditor/issues
3. Create new issue with:
   - Your operating system
   - Error message screenshot
   - What step you're stuck on

**We're here to help!** 🤝

---

## 🎉 Success?

Once the app is running:
- ⭐ Star the project on GitHub
- 📣 Share with friends
- 🐛 Report bugs if you find any
- 💡 Suggest features

**Welcome to the LibrePDF Editor community!**
