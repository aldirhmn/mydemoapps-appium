## 📱 Stockbit Android Automation Assessment

Android UI Automation Framework using Appium + Cucumber + TestNG

## 📌 Overview

This project is an Android UI automation framework built to automate the MyDemoApp (Sauce Labs Demo App) using:

- Appium
- Cucumber (BDD)
- TestNG
- Maven
- Allure Reporting
- Page Object Model (POM)

The framework is designed to be:

- Scalable
- CI-friendly
- Easy to maintain
- Readable for both QA & non-technical stakeholders

## 🧪 Application Under Test

- App Name: MyDemoApp
- Package: com.saucelabs.mydemoapp.android
- Platform: Android
- Automation Engine: UiAutomator2

## 🛠 Tech Stack

| Tool               | Purpose                       |
|--------------------|-------------------------------|
| Java 11            | Programming language          |
| Appium Java Client | Mobile automation             |
| Cucumber           | BDD framework                 |
| TestNG             | Test runner                   |
| Maven              | Dependency & build management |
| Allure             | Test reporting                |
| Log4j / SLF4J      | Logging                       |

## 📂 Project Structure

```aiignore
stockbit-android-assessment
│
├── src/test/java
│   ├── base
│   │   └── DriverManager.java
│   │
│   ├── hooks
│   │   └── Hooks.java
│   │
│   ├── pages
│   │   ├── login
│   │   │   └── LoginPage.java
│   │   ├── dashboard
│   │   │   └── ProductPage.java
│   │   ├── cart
│   │   │   └── CartPage.java
│   │   └── checkout
│   │       └── CheckoutPage.java
│   │
│   ├── runners
│   │   ├── TestRunner.java
│   │   ├── AddToCartTest.java
│   │   └── CheckoutTest.java
│   │
│   ├── steps
│   │   ├── LoginSteps.java
│   │   ├── AddToCartSteps.java
│   │   └── CheckoutSteps.java
│   │
│   └── utils
│       ├── ConfigReader.java
│       ├── WaitUtil.java
│       ├── ScreenshotUtil.java
│       └── ScenarioContext.java
│
├── src/test/resources
│   ├── features
│   │   ├── Login
│   │   │   └── login.feature
│   │   └── EndToEnd
│   │       └── checkout.feature
│   │
│   ├── config
│   │   └── android.properties
│   │
│   └── suites
│       └── EndToEndSuite.xml
│
├── pom.xml
└── README.md

```

## ⚙️ Configuration

### android.properties

```aiignore
platformName=Android
automationName=UiAutomator2
deviceName=RR8NC04VAPB

appPackage=com.saucelabs.mydemoapp.android

noReset=true
autoGrantPermissions=true
newCommandTimeout=240
uiautomator2ServerLaunchTimeout=60000

appiumServerUrl=http://127.0.0.1:4723
```

## ▶️ Running Tests

### 🔹 Run All Tests

```bash
mvn clean test
```

### 🔹 Run Specific Test Suite

```bash
mvn clean test -Dcucumber.filter.tags="@LoginPositive"
```

```bash
mvn clean test -Dcucumber.filter.tags="@AddToCart"
```

```bash
mvn clean test -Dcucumber.filter.tags="@Checkout"
```

## 🧾 Test Scenarios

### ✅ Login

Successful login with valid credentials

### ✅ Add To Cart

- Select product
- Set quantity
- Add to cart
- Verify product in cart

### ✅ Checkout (End-to-End)

- Proceed from cart
- Login if required
- Fill shipping information
- Fill payment information
- Verify order confirmation

## 📊 Allure Reporting

After test execution, generate Allure report using:

### Generate Report

```bash
allure open target/allure-report
```

### Open Report

```bash
allure serve target/allure-results
```
