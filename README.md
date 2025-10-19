# WATERMAN - Water Meter Reading App

## Overview

WATERMAN is an Android application designed to streamline the process of reading and managing water meters for ONEP (Office National de l'Eau Potable). Developed as part of an internship project, this application utilizes modern Android technologies and ML Kit for text recognition to automate meter reading capture and processing.

This project is fully documented in the [Official Internship Report](rapport%20de%20stage.pdf) (rapport de stage.pdf).

## Features

- 📸 Camera Integration for Meter Reading
- 🔍 ML Kit Text Recognition for Automated Reading
- 👥 User Management System
- 📊 Consumption Tracking
- 📱 User-friendly Arabic Interface
- 📄 PDF Report Generation
- 📱 Material Design UI

## Technical Specifications

- **Minimum SDK Version**: 24 (Android 7.0)
- **Target SDK Version**: 35
- **Language**: Java
- **Build System**: Gradle (Kotlin DSL)
- **Architecture**: Single Activity with Multiple Screens

### Dependencies

```gradle
- AndroidX AppCompat
- Google Material Design Components
- ML Kit Text Recognition
- ML Kit Image Labeling
- ML Kit Face Detection
- iText PDF Library
```

## Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/sensi/waterman/
│   │   │   ├── Activities
│   │   │   │   ├── SplashActivity.java
│   │   │   │   ├── HomeActivity.java
│   │   │   │   ├── MainActivity.java
│   │   │   │   └── ...
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   ├── drawable/
│   │   │   └── values/
│   │   └── AndroidManifest.xml
│   └── test/
└── build.gradle.kts
```

## Features in Detail

1. **Splash Screen**
   - Custom animated entry point
   - Branded app introduction

2. **Home Screen**
   - Dashboard for main functionalities
   - Navigation drawer for easy access

3. **Counter Management**
   - Add new water meters
   - View existing meters
   - Track consumption history

4. **User Management**
   - Customer information storage
   - Owner details tracking
   - Usage history

5. **Meter Reading**
   - Camera integration
   - ML Kit text recognition
   - Automated data capture

6. **Report Generation**
   - PDF report creation
   - Consumption summaries
   - Billing information

## Permissions Required

The app requires the following permissions:

```xml
- CAMERA
- WRITE_EXTERNAL_STORAGE
- READ_EXTERNAL_STORAGE
```

## Build and Installation

### Prerequisites
- Android Studio Electric Eel or newer
- JDK 11 or higher
- Android SDK with minimum API 24
- ML Kit dependencies
- Camera-compatible Android device

### Installation Steps
1. Clone the repository
2. Open the project in Android Studio
3. Sync Gradle files
4. Configure ML Kit dependencies
5. Build and run on your device or emulator

### First-Time Setup
1. Grant required permissions (Camera, Storage)
2. Log in with provided credentials:
   - Admin: username="issam", password="issam123"
   - User: Contact system administrator
3. Configure initial settings
4. Start using the application

## Development

### Build Requirements
- Android Studio Electric Eel or newer
- JDK 11 or higher
- Android SDK with minimum API 24
- ML Kit SDK
- iText PDF Library

### Development Setup
1. Clone the repository
2. Configure Android Studio settings
3. Install required dependencies
4. Set up ML Kit credentials
5. Configure database settings


## Contributing

This project was developed as part of an internship at ONEP. While it is primarily maintained for ONEP's use, constructive contributions are welcome:

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Submit a pull request

Please refer to the [Internship Report](rapport%20de%20stage.pdf) for project context and guidelines.

## License

This project is proprietary software developed for ONEP (Office National de l'Eau Potable). All rights reserved.

## Project Context

This application was developed during an internship at ONEP (Office National de l'Eau Potable) to address the challenges in water meter reading and management. The project aims to:

1. Automate the meter reading process
2. Reduce human error in readings
3. Streamline billing and reporting
4. Improve customer service
5. Enhance data management and tracking

For complete project analysis, methodology, and results, please refer to the [Official Internship Report](rapport%20de%20stage.pdf).

## Documentation

The project documentation is available in multiple formats:

### Official Documentation
- [Internship Report (PDF)](rapport%20de%20stage.pdf) - Complete project analysis and implementation details

### Additional Resources
- [API Documentation](docs/api_documentation.pdf) - Detailed API reference
- [Database Schema](docs/WATERMAN_documentation.md#database-schema) - Database structure and relationships
- [Implementation Guide](docs/WATERMAN_documentation.md#technical-implementation) - Technical implementation details

## Developer

Developed by [Issam SENSI](https://issamsensi.com)

- Portfolio: [issamsensi.com](https://issamsensi.com)
- Project Documentation: [rapport de stage.pdf](rapport%20de%20stage.pdf)
- Contact: Through the portfolio website

## Support and Contact

For more information, support, or to report issues:
1. Visit the developer's portfolio at [issamsensi.com](https://issamsensi.com)
2. Review the [Official Internship Report](rapport%20de%20stage.pdf)
3. Use the contact form on the portfolio website
4. Create an issue in the project repository