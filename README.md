# Android Finance Manager

A comprehensive personal finance management application for Android, built with Kotlin and modern Android architecture components.

## 🚀 Features

### ✅ Implemented
- **Multi-Account Management** - Support for Current Accounts, Savings & Investments, and Debt Accounts
- **Account Creation** - Add accounts with custom names, types, currencies, and opening balances
- **Multi-Currency Support** - Built-in support for major world currencies (USD, EUR, GBP, JPY, CAD, AUD, CHF, CNY, INR)
- **Material Design UI** - Modern Android interface with bottom navigation and Material Components
- **Room Database** - Local SQLite database with Room ORM for data persistence
- **MVVM Architecture** - Clean architecture with ViewModels, LiveData, and Repository pattern

### 🔄 Planned Features
- **Transaction Tracking** - Add income and expense transactions with categorization
- **Financial Summary** - Total wealth calculations with current balance, savings, debt, and investment overview
- **Settings Management** - User profile and base currency configuration
- **Comprehensive Testing** - Unit tests for business logic and database operations

## 🏗️ Architecture

### Database Schema
- **Users** - User profile information and base currency settings
- **Currencies** - Supported currencies with codes, names, and symbols
- **Accounts** - User accounts with types, currencies, and opening balances
- **Categories** - Transaction categories for income and expense classification
- **Transactions** - Financial transactions linked to accounts and categories

### Technical Stack
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (SQLite)
- **UI**: Material Design Components
- **Navigation**: Navigation Component with Bottom Navigation
- **Dependency Injection**: Manual DI with Repository pattern
- **Build System**: Gradle with Kotlin DSL

## 🛠️ Development Setup

### Prerequisites
- Android Studio (latest stable version)
- Android SDK API 24+ (Android 7.0)
- Java 11 or higher

### Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/andydel/finance-manager-android.git
   cd finance-manager-android
   ```

2. **Configure Android SDK**
   - Copy `local.properties.template` to `local.properties`
   - Update the SDK path:
     ```
     sdk.dir=/path/to/your/Android/Sdk
     ```

3. **Open in Android Studio**
   - Open the project root directory in Android Studio
   - Wait for Gradle sync to complete
   - Build and run the project

### Project Structure
```
finance-manager-android/
├── financemanager/                     # Main application module
│   ├── src/main/java/com/financemanager/
│   │   ├── data/                       # Data layer
│   │   │   ├── dao/                    # Room DAOs
│   │   │   ├── database/               # Database configuration
│   │   │   ├── entity/                 # Database entities
│   │   │   └── repository/             # Repository pattern
│   │   └── ui/                         # UI layer
│   │       ├── accounts/               # Current accounts screen
│   │       ├── debt/                   # Debt accounts screen
│   │       ├── savings/                # Savings & investments screen
│   │       ├── settings/               # Settings screen
│   │       ├── shared/                 # Shared UI components
│   │       └── summary/                # Financial summary screen
│   └── src/main/res/                   # Resources (layouts, drawables, etc.)
├── docs/                               # Project documentation
├── build.gradle.kts                    # Project-level build configuration
├── settings.gradle.kts                 # Project settings
└── README.md                           # This file
```

## 🏦 Database Design

The application follows the design specifications from the [project wiki](https://github.com/andydel/finance-manager-android/wiki/Android-Finance-Manager):

### Core Entities
- **Account Balance Calculation**: `initial balance + transactions in order`
- **Multi-Currency Support**: Accounts can have different currencies
- **Account Types**: Current, Savings, Investment, Debt
- **Transaction Categories**: Predefined and custom categories for expense tracking

### Data Flow
1. User creates accounts with opening balances
2. Transactions are recorded against specific accounts
3. Current balance is calculated dynamically from opening balance + transaction history
4. Summary screen aggregates all account balances for wealth overview

## 🧪 Testing

### Running Tests
```bash
# Unit tests
./gradlew test

# Android instrumentation tests
./gradlew connectedAndroidTest

# All tests
./gradlew check
```

### Test Coverage
- **Database Tests** - Room entity and DAO testing
- **Repository Tests** - Data access layer validation
- **ViewModel Tests** - Business logic verification
- **UI Tests** - User interface and navigation testing

## 🚀 Build and Deploy

### Development Build
```bash
./gradlew assembleDebug
```

### Release Build
```bash
./gradlew assembleRelease
```

### APK Location
Built APKs are located in `financemanager/build/outputs/apk/`

## 🔧 Configuration

### Dependencies
- **AndroidX Core**: Modern Android development
- **Material Components**: Google's Material Design
- **Room**: Database ORM with coroutines support
- **Navigation**: Fragment navigation with bottom navigation
- **ViewModel & LiveData**: Architecture components for UI state management

### Gradle Configuration
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34 (Android 14)
- **Java Version**: 11
- **Kotlin JVM Target**: 11

## 📋 Development Rules

This project follows the development standards defined in `docs/Rules.md`:
- ✅ Complete work properly, no shortcuts
- ✅ Real APIs and data processing only
- ✅ Systematic bug fixing, no workarounds
- ✅ Unit tests for all business logic
- ✅ Small, descriptive commit messages
- ✅ Clean directory structure

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Follow the coding standards in `docs/Rules.md`
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Built with [Claude Code](https://claude.ai/code)
- Following Android development best practices
- Material Design guidelines for UI/UX
- Room database architecture patterns

---

**Status**: 🟡 In Development - Core functionality implemented, transaction features in progress