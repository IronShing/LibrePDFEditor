# LibrePDF Editor

<p align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" alt="LibrePDF Editor Logo" width="120"/>
</p>

<p align="center">
  <strong>A powerful, free, and open-source PDF editor for Android</strong>
</p>

<p align="center">
  <a href="https://f-droid.org/packages/com.librepdfeditor">
    <img src="https://fdroid.gitlab.io/artwork/badge/get-it-on.png" alt="Get it on F-Droid" height="80">
  </a>
</p>

---

## ✨ Features

### 📄 PDF Viewing
- **Smooth Performance**: Fast and responsive PDF rendering
- **Zoom & Scroll**: Pinch to zoom, smooth scrolling
- **Night Mode**: Comfortable reading in low light
- **Page Navigation**: Quick page jumping and thumbnails
- **Bookmark Support**: Save and navigate to bookmarks

### ✏️ Annotation Tools
- **Highlight**: Mark important text in multiple colors
- **Underline**: Emphasize text passages
- **Strikethrough**: Mark text for deletion
- **Freehand Drawing**: Sketch and draw on PDFs
- **Text Annotations**: Add notes and comments
- **Image Insertion**: Add images to your PDFs
- **Digital Signatures**: Sign documents digitally

### 📑 Page Management
- **Add Pages**: Insert new blank pages
- **Delete Pages**: Remove unwanted pages
- **Rotate Pages**: Rotate individual or all pages
- **Reorder Pages**: Drag and drop to reorganize
- **Extract Pages**: Create new PDFs from selected pages

### 🔧 Advanced Features
- **Merge PDFs**: Combine multiple PDF files
- **Split PDF**: Divide PDFs into separate documents
- **Search**: Full-text search within documents
- **Form Filling**: Fill out PDF forms
- **Export**: Save in various formats
- **Compress**: Reduce PDF file size
- **No Watermarks**: All exports are clean

### 🔒 Privacy & Freedom
- ✅ **100% Free and Open Source** (GPL-3.0)
- ✅ **No Ads** - Ever!
- ✅ **No Tracking** - Your privacy is respected
- ✅ **No Analytics** - We don't collect your data
- ✅ **Offline First** - Works without internet
- ✅ **No Account Required** - Start using immediately
- ✅ **F-Droid Ready** - Built with F-Droid principles

---

## 🚀 Getting Started

### Installation

#### F-Droid (Recommended)
```bash
# Add to F-Droid repository
# Search for "LibrePDF Editor"
# Install
```

#### Building from Source
```bash
# Clone the repository
git clone https://github.com/IronShing/LibrePDFEditor.git
cd LibrePDFEditor

# Build the app
./gradlew assembleRelease

# Install on device
./gradlew installRelease
```

### Requirements
- Android 7.0 (API 24) or higher
- ~50 MB storage space

---

## 🛠️ Technology Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Design**: Material Design 3
- **PDF Rendering**: AndroidPdfViewer (based on PdfiumAndroid)
- **PDF Manipulation**: Apache PDFBox Android
- **Architecture**: MVVM with ViewModels
- **Build System**: Gradle (Kotlin DSL)

---

## 📱 Screenshots

<p align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1.png" width="200" alt="Home Screen"/>
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" width="200" alt="PDF Editor"/>
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/3.png" width="200" alt="Annotation Tools"/>
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/4.png" width="200" alt="Page Management"/>
</p>

---

## 🤝 Contributing

We welcome contributions from the community! Here's how you can help:

1. **Fork the repository**
2. **Create a feature branch**: `git checkout -b feature/amazing-feature`
3. **Commit your changes**: `git commit -m 'Add amazing feature'`
4. **Push to the branch**: `git push origin feature/amazing-feature`
5. **Open a Pull Request**

### Development Setup

```bash
# Clone your fork
git clone https://github.com/YOUR_USERNAME/LibrePDFEditor.git
cd LibrePDFEditor

# Open in Android Studio
# File > Open > Select LibrePDFEditor directory

# Build and run
./gradlew assembleDebug
./gradlew installDebug
```

### Code Style
- Follow [Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Use meaningful variable and function names
- Add comments for complex logic
- Write tests for new features

---

## 📋 Roadmap

- [ ] OCR (Optical Character Recognition)
- [ ] PDF/A conversion
- [ ] Redaction tools
- [ ] Advanced form designer
- [ ] Cloud storage integration (optional)
- [ ] Tablet optimization
- [ ] Multi-window support
- [ ] More export formats (EPUB, HTML, etc.)
- [ ] Accessibility improvements
- [ ] Localization (more languages)

---

## 🐛 Bug Reports & Feature Requests

Found a bug or have a feature idea? Please [open an issue](https://github.com/IronShing/LibrePDFEditor/issues) on GitHub.

When reporting bugs, please include:
- Android version
- Device model
- Steps to reproduce
- Expected vs actual behavior
- Screenshots (if applicable)

---

## 📄 License

This project is licensed under the **GNU General Public License v3.0** (GPL-3.0).

```
LibrePDF Editor - A free and open-source PDF editor for Android
Copyright (C) 2025

This program is free software: you can redistribute it and/or modify
it under the terms of the GNU General Public License as published by
the Free Software Foundation, either version 3 of the License, or
(at your option) any later version.

This program is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
GNU General Public License for more details.

You should have received a copy of the GNU General Public License
along with this program. If not, see <https://www.gnu.org/licenses/>.
```

See [LICENSE](LICENSE) for the full license text.

---

## 🙏 Acknowledgments

This project uses the following open-source libraries:

- [AndroidPdfViewer](https://github.com/barteksc/AndroidPdfViewer) - GPL-3.0
- [PDFBox Android](https://github.com/TomRoush/PdfBox-Android) - Apache 2.0
- [Jetpack Compose](https://developer.android.com/jetpack/compose) - Apache 2.0
- [Material Design](https://material.io/) - Apache 2.0
- [Kotlin](https://kotlinlang.org/) - Apache 2.0

Special thanks to:
- The F-Droid community for promoting free and open-source software
- All contributors who help improve this project
- Users who provide feedback and report issues

---

## 📞 Contact

- **GitHub Issues**: [Report bugs or request features](https://github.com/IronShing/LibrePDFEditor/issues)
- **Project Repository**: [https://github.com/IronShing/LibrePDFEditor](https://github.com/IronShing/LibrePDFEditor)

---

## ⭐ Star History

If you find this project useful, please consider giving it a star on GitHub!

---

<p align="center">
  Made with ❤️ for the F-Droid community
</p>

<p align="center">
  <strong>Freedom • Privacy • Open Source</strong>
</p>
