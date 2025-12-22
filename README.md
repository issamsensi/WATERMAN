# WATERMAN - Water Meter Reading App

## Overview

WATERMAN is an Android application designed to streamline the process of reading and managing water meters for ONEP (Office National de l'Eau Potable). Developed as part of an internship project, this application utilizes modern Android technologies and ML Kit for text recognition to automate meter reading capture and processing.

**Enhanced Version 1.0** - Now with enterprise-grade security, modern architecture, and Material Design 3 UI.

This project is fully documented in the [Official Internship Report](rapport%20de%20stage.pdf) (rapport de stage.pdf).

## ✨ Key Features

### Core Functionality
- 📸 **Camera Integration** - Capture meter readings with device camera
- 🔍 **ML Kit OCR** - Automated text recognition for meter numbers and consumption
- 👥 **User Management** - Complete user administration with role-based access
- 📊 **Consumption Tracking** - Monitor water usage over time
- 💰 **Automated Billing** - Calculate charges based on consumption
- 📄 **PDF Generation** - Create professional invoices and reports
- 📱 **Arabic Interface** - User-friendly Arabic language support

### Security Features 🔒
- 🔐 **Password Hashing** - SHA-256 encryption for all passwords
- 🛡️ **SQL Injection Prevention** - Parameterized queries throughout
- ✅ **Input Validation** - Comprehensive validation for all user inputs
- 🔑 **Role-Based Access** - Admin and User role separation
- 🔒 **Secure Storage** - Protected data storage using Android best practices

### Modern Architecture
- 🏗️ **Repository Pattern** - Clean data access layer
- 📦 **Utility Classes** - Reusable security, validation, and date utilities
- 🎨 **Material Design 3** - Modern, beautiful UI components
- 🧵 **Async Operations** - Background threading for database operations
- 📱 **Responsive Design** - Optimized for various screen sizes

## Technical Specifications

- **Minimum SDK Version**: 24 (Android 7.0)
- **Target SDK Version**: 35
- **Language**: Java 11
- **Build System**: Gradle (Kotlin DSL)
- **Architecture**: Repository Pattern with MVVM principles
- **Database**: SQLite (Version 7)
- **Security**: SHA-256 password hashing, SQL injection prevention

### Key Dependencies

```gradle
// AndroidX
- AndroidX AppCompat
- Google Material Design 3 Components

// ML Kit
- ML Kit Text Recognition (16.0.0)
- ML Kit Image Labeling (17.0.7)
- ML Kit Face Detection (16.1.5)

// PDF Generation
- iTextG (5.5.10)

// Architecture
- Custom Repository Pattern
- ExecutorService for async operations
```

### Architecture Components

- **Repository Layer** - `WaterMeterRepository` for data access
- **Security Layer** - `SecurityUtils` for encryption and validation
- **Validation Layer** - `ValidationUtils` for input validation
- **Utilities** - `Constants`, `DateUtils` for common operations

## Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/sensi/waterman/
│   │   │   ├── Activities
│   │   │   │   ├── SplashActivity.java
│   │   │   │   ├── MainActivity.java (Login)
│   │   │   │   ├── HomeActivity.java (Dashboard)
│   │   │   │   ├── ConfirmActivity.java (Reading Confirmation)
│   │   │   │   ├── CountersActivity.java (Counter Management)
│   │   │   │   ├── UsersActivity.java (User Management)
│   │   │   │   ├── AllCountersActivity.java
│   │   │   │   └── DetailActivity.java
│   │   │   ├── Models
│   │   │   │   ├── Counter.java
│   │   │   │   └── User.java
│   │   │   ├── Adapters
│   │   │   │   ├── CounterAdapter.java
│   │   │   │   ├── AdminCounterAdapter.java
│   │   │   │   └── UserAdapter.java
│   │   │   ├── database/
│   │   │   │   └── DatabaseHelper.java (Enhanced with security)
│   │   │   ├── repository/
│   │   │   │   └── WaterMeterRepository.java (NEW)
│   │   │   └── utils/
│   │   │       ├── Constants.java (NEW)
│   │   │       ├── SecurityUtils.java (NEW)
│   │   │       ├── ValidationUtils.java (NEW)
│   │   │       └── DateUtils.java (NEW)
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   ├── drawable/
│   │   │   ├── font/
│   │   │   └── values/
│   │   │       ├── colors.xml (Enhanced - 40+ colors)
│   │   │       ├── themes.xml (Material Design 3)
│   │   │       ├── styles.xml (Modern components)
│   │   │       ├── dimens.xml (NEW - Standardized dimensions)
│   │   │       └── strings.xml
│   │   └── AndroidManifest.xml
│   ├── androidTest/
│   └── test/
├── build.gradle.kts
└── Documentation/
    ├── IMPROVEMENTS.md (NEW)
    ├── SUMMARY.md (NEW)
    ├── MIGRATION_GUIDE.md (NEW)
    ├── QUICK_REFERENCE.md (NEW)
    └── CHECKLIST.md (NEW)
```

## Features in Detail

### 1. Authentication & Security 🔒
   - **Secure Login** - SHA-256 hashed passwords
   - **Role-Based Access** - Admin and User privileges
   - **Session Management** - Secure SharedPreferences
   - **Input Validation** - Comprehensive security checks
   - **SQL Injection Prevention** - Parameterized queries

### 2. Dashboard (Home Screen) 📊
   - **Statistics Overview** - Total, scanned, and pending counters
   - **Recent Readings** - Quick view of latest scans
   - **Navigation Drawer** - Easy access to all features
   - **Quick Actions** - FAB for camera access
   - **Role-Specific UI** - Different views for Admin/User

### 3. Counter Management (Admin) 🔢
   - **Add Counters** - Register new water meters
   - **View All Counters** - Complete list with search
   - **Delete Counters** - Remove outdated meters
   - **Counter Validation** - Format checking (e.g., M251383)
   - **Owner Information** - Track meter ownership

### 4. User Management (Admin) 👥
   - **Create Users** - Add new field workers
   - **Edit Users** - Update user information
   - **Delete Users** - Remove user accounts
   - **Role Assignment** - Set Admin or User roles
   - **Password Security** - Automatic hashing on creation

### 5. OCR Meter Reading 📸
   - **Camera Integration** - Direct capture from device
   - **ML Kit Recognition** - Automated text extraction
   - **Smart Parsing** - Meter number and consumption detection
   - **Confirmation Screen** - Verify before saving
   - **Error Handling** - Guidance for unclear readings

### 6. Reading Confirmation & Billing 💰
   - **Data Review** - Verify meter number and consumption
   - **Historical Comparison** - Compare with last reading
   - **Date Validation** - 30-day minimum between scans
   - **Automatic Calculation** - Bill amount based on consumption
   - **Reading History** - Track all previous readings

### 7. PDF Report Generation 📄
   - **Professional Invoices** - Formatted billing documents
   - **Customer Details** - Owner, location, meter info
   - **Consumption Data** - Current and historical usage
   - **Billing Information** - Charges and payment details
   - **File Management** - Save to device storage

## Permissions Required

The app requires the following permissions:

```xml
- CAMERA: For scanning water meters
- WRITE_EXTERNAL_STORAGE: For saving PDF invoices
- READ_EXTERNAL_STORAGE: For reading captured images
```

## Build and Installation

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 11 or higher
- Android SDK with API 24-35
- Gradle 8.0+
- Camera-compatible Android device

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/WATERMAN.git
   cd WATERMAN
   ```

2. **Open in Android Studio**
   - File → Open → Select project folder
   - Wait for Gradle sync to complete

3. **Build the project**
   ```bash
   ./gradlew clean assembleDebug
   ```

4. **Install on device**
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

### First-Time Setup

⚠️ **Important**: If upgrading from an older version, uninstall the app first due to database schema changes.

1. **Grant Permissions**
   - Camera (for meter scanning)
   - Storage (for PDF generation)

2. **Default Login Credentials**
   - **Admin**: username=`issam`, password=`issam123`
   - **User 1**: username=`ali`, password=`ali123`
   - **User 2**: username=`hassan`, password=`hassan123`

3. **Security Best Practices**
   - ✅ Change default passwords immediately
   - ✅ Create unique admin account
   - ✅ Use strong passwords (min 6 characters)
   - ✅ Assign roles appropriately

4. **Initial Configuration**
   - Add water meter counters
   - Create user accounts for field workers
   - Configure water pricing in `Constants.java` if needed
   - Test OCR with sample meters

5. **Start Using**
   - Admin: Manage users and counters
   - Users: Scan meters and generate reports

### Migration from Old Version

If you're upgrading from a previous version, please read [MIGRATION_GUIDE.md](MIGRATION_GUIDE.md) for detailed instructions.

## Security Features 🔒

### Implemented Security Measures

1. **Password Security**
   - ✅ SHA-256 hashing for all passwords
   - ✅ No plain text storage
   - ✅ Secure verification process
   - ✅ Minimum password requirements

2. **SQL Injection Prevention**
   - ✅ Parameterized queries throughout
   - ✅ Input sanitization
   - ✅ Validation before database operations
   - ✅ No string concatenation in SQL

3. **Input Validation**
   - ✅ Username format checking
   - ✅ Password strength validation
   - ✅ Counter number format validation
   - ✅ Consumption value validation
   - ✅ Date validation

4. **Access Control**
   - ✅ Role-based permissions (Admin/User)
   - ✅ Session management
   - ✅ Protected admin features
   - ✅ Secure logout

### Security Best Practices

- Change default passwords immediately after installation
- Use strong passwords (minimum 6 characters, mix of letters and numbers)
- Regularly backup database
- Monitor user activity
- Update app regularly for security patches
- Limit admin access to trusted personnel

## Performance Optimizations

- **Database Operations**: Background threading via ExecutorService
- **Cursor Management**: Proper closing in finally blocks
- **Memory Management**: No resource leaks
- **Query Optimization**: Efficient SQL queries
- **Image Processing**: Optimized ML Kit integration
- **PDF Generation**: Async processing

## Version History

### Version 1.0 Enhanced (December 2025)
**Major Security & Architecture Update**

#### 🔒 Security Enhancements
- Implemented SHA-256 password hashing
- Added SQL injection prevention
- Comprehensive input validation
- Secure session management

#### 🏗️ Architecture Improvements
- Repository pattern implementation
- Utility classes for common operations
- Background threading for database
- Better separation of concerns

#### 🎨 UI/UX Enhancements
- Material Design 3 components
- Enhanced color scheme (40+ colors)
- Standardized dimensions and spacing
- Modern button and card styles
- Improved typography system

#### 📝 Documentation
- Complete technical documentation
- Migration guides
- Quick reference guides
- Security best practices

#### 🐛 Bug Fixes
- Fixed string comparison bugs
- Resolved resource leaks
- Corrected manifest duplications
- Improved error handling

### Version 1.0 (Initial Release)
- Core meter reading functionality
- User and counter management
- OCR integration with ML Kit
- PDF report generation
- Basic authentication

## Troubleshooting

### Common Issues

**Issue**: Cannot login with credentials
- **Solution**: Ensure you've installed the latest version. Use default credentials after fresh install.

**Issue**: Camera not working
- **Solution**: Grant camera permission in Settings → Apps → WATERMAN → Permissions

**Issue**: OCR not recognizing meter
- **Solution**: Ensure good lighting, hold camera steady, meter numbers clearly visible

**Issue**: "Invalid username format" when adding user
- **Solution**: Username must be 3-20 alphanumeric characters

**Issue**: "Less than 30 days since last scan"
- **Solution**: 30-day minimum enforced between scans for the same meter

**Issue**: PDF generation fails
- **Solution**: Grant storage permission, ensure sufficient storage space

For more troubleshooting, see [QUICK_REFERENCE.md](QUICK_REFERENCE.md)

## System Requirements

### Minimum Requirements
- Android 7.0 (API 24) or higher
- 100 MB free storage
- Camera with autofocus
- 2GB RAM

### Recommended
- Android 10.0 (API 29) or higher
- 500 MB free storage
- 4GB RAM
- Good lighting conditions for OCR

## Development

### Build Requirements
- **Android Studio**: Hedgehog (2023.1.1) or newer
- **JDK**: 11 or higher
- **Android SDK**: API 24-35
- **Gradle**: 8.0+
- **ML Kit SDK**: Included in dependencies
- **iText PDF Library**: Included in dependencies

### Development Setup

1. **Clone and open project**
   ```bash
   git clone https://github.com/yourusername/WATERMAN.git
   cd WATERMAN
   ```
   - Open in Android Studio
   - Wait for Gradle sync

2. **Configure environment**
   - API 24+ emulator or physical device
   - Enable camera for testing OCR

3. **Build commands**
   ```bash
   # Debug build
   ./gradlew assembleDebug
   
   # Release build
   ./gradlew assembleRelease
   
   # Run tests
   ./gradlew test
   ```

### Code Organization

Clean architecture approach:

```
Presentation → Repository → Database
Activities → WaterMeterRepo → DatabaseHelper
                ↓
          Utils (Security, Validation)
```

### Key Components

- **Security Layer**: `SecurityUtils` - Password hashing, validation
- **Repository Layer**: `WaterMeterRepository` - Data access abstraction
- **Database Layer**: `DatabaseHelper` - SQLite operations
- **Validation Layer**: `ValidationUtils` - Input validation

### Coding Standards

- Java 11 features
- Material Design 3 guidelines
- SOLID principles
- Repository pattern
- Defensive programming
- Proper resource management

### Testing

```bash
# Unit tests
./gradlew test

# Instrumented tests
./gradlew connectedAndroidTest

# Lint checks
./gradlew lint
```

## Documentation

### User Documentation
- [Quick Reference Guide](QUICK_REFERENCE.md) - Get started quickly
- [Migration Guide](MIGRATION_GUIDE.md) - Upgrade from old version

### Technical Documentation
- [Improvements Summary](IMPROVEMENTS.md) - All enhancements detailed
- [Technical Summary](SUMMARY.md) - Executive overview
- [Checklist](CHECKLIST.md) - Complete feature list
- [Internship Report](rapport%20de%20stage.pdf) - Original project documentation

## Project Context

This application was developed during an internship at ONEP (Office National de l'Eau Potable) to address challenges in water meter reading and management. The project aims to:

1. Automate the meter reading process
2. Reduce human error in readings
3. Streamline billing and reporting
4. Improve customer service
5. Enhance data management and tracking

For complete project analysis, methodology, and results, refer to the [Official Internship Report](rapport%20de%20stage.pdf).

## Roadmap

### Planned Features (Future Versions)

#### High Priority
- [ ] Unit and integration tests
- [ ] ViewModel + LiveData implementation
- [ ] Database encryption
- [ ] Cloud backup/sync
- [ ] Biometric authentication

#### Medium Priority
- [ ] Dark theme support
- [ ] Multi-language support (full Arabic/English)
- [ ] Export/Import functionality
- [ ] Advanced analytics dashboard
- [ ] Bulk operations

#### Low Priority
- [ ] Offline mode with sync
- [ ] Real-time notifications
- [ ] GPS location tracking
- [ ] Photo attachments for readings
- [ ] Customer mobile app

## Acknowledgments

- **ONEP** - Office National de l'Eau Potable for project opportunity
- **Google ML Kit** - For text recognition capabilities
- **Material Design Team** - For design guidelines
- **iText** - For PDF generation library
- **Android Community** - For development resources

## Related Projects

- [ML Kit Text Recognition](https://developers.google.com/ml-kit/vision/text-recognition)
- [Material Design 3](https://m3.material.io/)
- [iText PDF](https://itextpdf.com/)

## Developer

Developed by [Issam SENSI](https://issamsensi.com)

- 🌐 Portfolio: [issamsensi.com](https://issamsensi.com)
- 📄 Project Documentation: [rapport de stage.pdf](rapport%20de%20stage.pdf)
- 💼 LinkedIn: [Connect on LinkedIn](https://linkedin.com/in/issamsensi)
- 📧 Contact: Through the portfolio website

## Support and Contact

### Documentation Resources
- [Quick Reference](QUICK_REFERENCE.md) - Fast answers
- [Migration Guide](MIGRATION_GUIDE.md) - Upgrade instructions
- [Improvements Summary](IMPROVEMENTS.md) - Technical details
- [Internship Report](rapport%20de%20stage.pdf) - Complete analysis

### Reporting Issues
Create an issue in the repository with:
- Clear problem description
- Steps to reproduce
- Expected vs actual behavior
- Device and Android version
- Log output (if available)

### Contact
- 🌐 Portfolio: [issamsensi.com](https://issamsensi.com)
- 💬 WhatsApp: +212696791852
- 💼 LinkedIn: [linkedin.com/in/issamsensi](https://linkedin.com/in/issamsensi)

## License

This project is proprietary software developed for ONEP (Office National de l'Eau Potable). All rights reserved.

### Usage Restrictions
- Commercial use requires written permission from ONEP
- Modification allowed for internal ONEP use only
- Distribution restricted to authorized personnel
- Source code confidentiality must be maintained

For licensing inquiries, contact ONEP administration.

---

## Statistics

- **Lines of Code**: ~5,000+
- **Activities**: 10
- **Utility Classes**: 5
- **Database Tables**: 3
- **Supported Languages**: Arabic (Primary), English (Partial)
- **Security Features**: 5 major implementations
- **Dependencies**: 10+ libraries
- **Documentation Files**: 8

---

**Last Updated**: December 23, 2025  
**Version**: 1.0 Enhanced  
**Database Version**: 7  
**Status**: ✅ Production Ready

---

Made with ❤️ for ONEP by [Issam SENSI](https://issamsensi.com)
- Quick reference guides
- Security best practices

#### 🐛 Bug Fixes
- Fixed string comparison bugs
- Resolved resource leaks
- Corrected manifest duplications
- Improved error handling

### Version 1.0 (Initial Release)
- Core meter reading functionality
- User and counter management
- OCR integration with ML Kit
- PDF report generation
- Basic authentication

## Troubleshooting

### Common Issues

**Issue**: Cannot login with credentials
- **Solution**: Ensure you've installed the latest version. Use default credentials after fresh install.

**Issue**: Camera not working
- **Solution**: Grant camera permission in Settings → Apps → WATERMAN → Permissions

**Issue**: OCR not recognizing meter
- **Solution**: Ensure good lighting, hold camera steady, meter numbers clearly visible

**Issue**: "Invalid username format" when adding user
- **Solution**: Username must be 3-20 alphanumeric characters

**Issue**: "Less than 30 days since last scan"
- **Solution**: 30-day minimum enforced between scans for the same meter

**Issue**: PDF generation fails
- **Solution**: Grant storage permission, ensure sufficient storage space

For more troubleshooting, see [QUICK_REFERENCE.md](QUICK_REFERENCE.md)

## System Requirements

### Minimum Requirements
- Android 7.0 (API 24) or higher
- 100 MB free storage
- Camera with autofocus
- 2GB RAM

### Recommended
- Android 10.0 (API 29) or higher
- 500 MB free storage
- 4GB RAM
- Good lighting conditions for OCR
- Use strong passwords (minimum 6 characters, mix of letters and numbers)
- Regularly backup database
- Monitor user activity
This project was developed as part of an internship at ONEP. While it is primarily maintained for ONEP's use, constructive contributions are welcome:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Contribution Guidelines
- Follow existing code style and patterns
- Use the provided utility classes
- Maintain security standards
- Add appropriate documentation
- Test thoroughly before submitting
- Update README if adding features

Please refer to the [Internship Report](rapport%20de%20stage.pdf) for project context and guidelines.