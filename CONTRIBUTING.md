# Contributing to LibrePDF Editor

Thank you for your interest in contributing to LibrePDF Editor! This document provides guidelines and instructions for contributing.

## Getting Started

### Prerequisites

- Android Studio (latest stable version recommended)
- JDK 17 or higher
- Android SDK with API 34 installed
- Git

### Setting Up Development Environment

1. **Clone the repository**
   ```bash
   git clone https://github.com/IronShing/LibrePDFEditor.git
   cd LibrePDFEditor
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the cloned repository
   - Wait for Gradle sync to complete

3. **Build the project**
   ```bash
   ./gradlew assembleDebug
   ```

4. **Run on device/emulator**
   - Connect an Android device or start an emulator
   - Click "Run" in Android Studio or use:
   ```bash
   ./gradlew installDebug
   ```

## Code Guidelines

### Kotlin Style Guide

We follow the [official Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html):

- Use 4 spaces for indentation
- Use camelCase for function and variable names
- Use PascalCase for class names
- Maximum line length: 120 characters
- Add meaningful comments for complex logic

### Jetpack Compose Guidelines

- Keep composable functions small and focused
- Use state hoisting when appropriate
- Follow Material Design 3 guidelines
- Use remember and derivedStateOf appropriately
- Avoid side effects in composition

### Architecture

- **MVVM Pattern**: Use ViewModels for business logic
- **Separation of Concerns**: Keep UI, business logic, and data layers separate
- **Repository Pattern**: For data operations
- **Dependency Injection**: Manual DI is used (keep it simple)

## Contribution Workflow

### 1. Create an Issue

Before starting work, create or find an issue describing:
- What you want to change/add
- Why it's needed
- How you plan to implement it

### 2. Fork and Branch

```bash
# Fork the repository on GitHub
# Clone your fork
git clone https://github.com/YOUR_USERNAME/LibrePDFEditor.git
cd LibrePDFEditor

# Create a feature branch
git checkout -b feature/your-feature-name
# or for bug fixes
git checkout -b fix/bug-description
```

### 3. Make Changes

- Write clean, readable code
- Follow the style guidelines
- Add comments for complex logic
- Update documentation if needed

### 4. Test Your Changes

- Test on multiple Android versions (minimum API 24)
- Test on different screen sizes
- Ensure no regressions
- Test with real PDF files

### 5. Commit Your Changes

Write clear, descriptive commit messages:

```bash
git add .
git commit -m "Add feature: brief description

Detailed explanation of what was changed and why.
Fixes #issue_number"
```

### 6. Push and Create Pull Request

```bash
git push origin feature/your-feature-name
```

Then create a Pull Request on GitHub with:
- Clear title describing the change
- Description of what was changed
- Reference to related issues
- Screenshots/recordings if UI changes

## What to Contribute

### Good First Issues

- UI improvements
- Documentation enhancements
- Bug fixes
- Adding translations
- Writing tests

### Feature Requests

- OCR capabilities
- Additional export formats
- Accessibility improvements
- Performance optimizations

### Code Review Process

1. A maintainer will review your PR
2. Address any requested changes
3. Once approved, it will be merged

## F-Droid Compatibility

**IMPORTANT**: All contributions must maintain F-Droid compatibility:

### ✅ Allowed
- Open-source libraries with compatible licenses (Apache, MIT, GPL, etc.)
- Pure Kotlin/Java code
- Android SDK components
- JitPack dependencies

### ❌ Not Allowed
- Google Play Services
- Firebase
- Proprietary SDKs
- Closed-source libraries
- Tracking or analytics libraries
- Non-free assets

## Testing

### Manual Testing Checklist

- [ ] App builds successfully
- [ ] No crashes on startup
- [ ] Can open PDF files
- [ ] All annotation tools work
- [ ] Can save changes
- [ ] Page management works
- [ ] Search functionality works
- [ ] UI is responsive
- [ ] Works on different screen sizes
- [ ] Dark mode works correctly

### Future: Automated Testing

We plan to add:
- Unit tests for ViewModels
- UI tests with Compose Testing
- Integration tests

## Documentation

When adding features, update:
- README.md (if user-facing)
- Code comments
- This CONTRIBUTING guide (if process changes)

## Communication

- **Issues**: For bugs and feature requests
- **Pull Requests**: For code contributions
- **Discussions**: For questions and ideas

## License

By contributing, you agree that your contributions will be licensed under the GPL-3.0 License.

## Recognition

Contributors will be recognized in:
- README.md (if significant contribution)
- Release notes
- Git commit history

## Questions?

If you have questions:
1. Check existing issues and discussions
2. Read the documentation
3. Open a new issue with the "question" label

Thank you for contributing to LibrePDF Editor! 🎉
