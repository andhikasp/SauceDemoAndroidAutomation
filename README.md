# Sauce Demo Android Automation

Automated testing project for Sauce Labs Android mobile application using Appium, Cucumber BDD, and Java with Page Object Model (POM) design pattern.

## 📋 Table of Contents

- [Project Overview](#-project-overview)
- [Technologies Used](#-technologies-used)
- [Project Structure](#-project-structure)
- [Prerequisites](#-prerequisites)
- [Installation](#-installation)
- [Running Tests](#-running-tests)
- [Test Scenarios](#-test-scenarios)
- [Test Demo Video](#-test-demo-video)
- [Test Reports](#-test-reports)

## 🎯 Project Overview

This project demonstrates mobile test automation for the Sauce Labs Demo Android application. It implements automated test scenarios for core functionalities including user login and product purchase flows using the Cucumber BDD framework with Appium.

## 🛠 Technologies Used

| Technology             | Version | Purpose                       |
| ---------------------- | ------- | ----------------------------- |
| **Java**               | 17      | Programming Language          |
| **Appium Java Client** | 8.6.0   | Mobile Automation Framework   |
| **Selenium**           | 4.13.0  | WebDriver Support             |
| **Cucumber**           | 7.14.0  | BDD Framework                 |
| **JUnit**              | 4.13.2  | Test Runner                   |
| **Maven**              | -       | Build & Dependency Management |

## 📁 Project Structure

```
SauceDemoAndroidAutomation/
├── src/
│   └── test/
│       ├── java/
│       │   └── saucedemo/
│       │       ├── pages/              # Page Object Model classes
│       │       │   ├── LoginPage.java
│       │       │   ├── ProductPage.java
│       │       │   ├── CartPage.java
│       │       │   └── CheckoutPage.java
│       │       ├── steps/              # Cucumber step definitions
│       │       │   ├── Hooks.java      # Setup & Teardown
│       │       │   ├── LoginSteps.java
│       │       │   └── PurchaseSteps.java
│       │       └── runners/
│       │           └── TestRunner.java # Test execution configuration
│       └── resources/
│           └── features/               # Gherkin feature files
│               ├── Login.feature
│               └── Purchase.feature
├── target/                             # Test reports & build artifacts
├── pom.xml                             # Maven configuration
└── README.md
```

## ✅ Prerequisites

Before running the tests, ensure you have the following installed:

1. **Java Development Kit (JDK) 17 or higher**

   ```bash
   java -version
   ```

2. **Maven**

   ```bash
   mvn -version
   ```

3. **Node.js & npm** (for Appium)

   ```bash
   node -v
   npm -v
   ```

4. **Appium Server**

   ```bash
   npm install -g appium
   appium -v
   ```

5. **Android SDK & Android Emulator/Device**
   - Android Studio with SDK installed
   - Android Emulator configured or physical device connected
   - Enable USB Debugging on device

6. **Sauce Labs Demo App**
   - Download the APK from [Sauce Labs GitHub](https://github.com/saucelabs/sample-app-mobile/releases)
   - Install on your emulator/device

## 🚀 Installation

### 1. Clone the Repository

```bash
git clone https://github.com/andhikasp/SauceDemoAndroidAutomation.git
cd SauceDemoAndroidAutomation
```

### 2. Install Dependencies

```bash
mvn clean install
```

### 3. Start Appium Server

Open a new terminal and run:

```bash
appium
```

The server should start on `http://127.0.0.1:4723`

### 4. Configure Device

Ensure your Android emulator is running or device is connected:

```bash
adb devices
```

You should see your device listed.

## 🏃 Running Tests

### Run All Tests

```bash
mvn test
```

### Run Specific Feature

```bash
mvn test -Dcucumber.options="src/test/resources/features/Login.feature"
```

### Run Tests with Specific Tags

```bash
mvn test -Dcucumber.options="--tags @PositiveTest"
```

## 📝 Test Scenarios

### 1. Login Feature

**Feature File:** `src/test/resources/features/Login.feature`

| Scenario      | Description                                  | Steps                                                                                                                                                         |
| ------------- | -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Success Login | Verify user can login with valid credentials | 1. Open login page<br>2. Enter username: `standard_user`<br>3. Enter password: `secret_sauce`<br>4. Click login button<br>5. Verify "PRODUCTS" text displayed |

### 2. Purchase Feature

**Feature File:** `src/test/resources/features/Purchase.feature`

| Scenario                  | Description                               | Steps                                                                                                                                                                                                                                                                                                            |
| ------------------------- | ----------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Successfully buy products | Complete purchase flow for multiple items | 1. Login with valid credentials<br>2. Add "Sauce Labs Backpack" to cart<br>3. Add "Sauce Labs Bike Light" to cart<br>4. Open cart<br>5. Click checkout<br>6. Fill shipping info (First: Andhika, Last: Surya, Zip: 12440)<br>7. Click continue<br>8. Click finish<br>9. Verify "THANK YOU FOR YOU ORDER" message |

## 🎥 Test Demo Video

Watch the complete test execution demonstration:

[![Test Execution Demo](https://img.shields.io/badge/▶️-Watch_Demo-red?style=for-the-badge&logo=googledrive)](https://drive.google.com/file/d/1LpMebAJ5LQ5KGegJAuD29brZUOi2eSWx/view?usp=drive_link)

The video demonstrates:

- ✅ Complete test suite execution
- ✅ Login scenario validation
- ✅ End-to-end purchase flow
- ✅ Test results and reporting

## 📊 Test Reports

After running tests, reports are generated in:

- **HTML Report:** `target/cucumber-reports.html`
- **JSON Report:** `target/cucumber.json`

Open the HTML report in your browser:

```bash
# Windows
start target/cucumber-reports.html

# Mac/Linux
open target/cucumber-reports.html
```

## 🏗 Design Patterns Used

### Page Object Model (POM)

- Separates page elements and actions into dedicated classes
- Improves code maintainability and reusability
- Located in `src/test/java/saucedemo/pages/`

### Cucumber BDD

- Business-readable test scenarios
- Gherkin syntax for feature files
- Step definitions map to Java methods

### Hooks Pattern

- `@Before`: Initialize Appium driver before each scenario
- `@After`: Quit driver after each scenario
- Ensures clean test state

## 🔧 Configuration

### Appium Capabilities

The test configuration is defined in `Hooks.java`:

```java
- Platform: Android
- Automation: UiAutomator2
- App Package: com.swaglabsmobileapp
- App Activity: com.swaglabsmobileapp.MainActivity
- Appium Server: http://127.0.0.1:4723
- Implicit Wait: 10 seconds
- Command Timeout: 60 seconds
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📧 Contact

**Andhika Surya Putra**

- GitHub: [@andhikasp](https://github.com/andhikasp)

## 📄 License

This project is created for educational and demonstration purposes.

---

**Happy Testing! 🚀**
