# MobileAppTestProject

Automated tests for the Android app **The Simplest Stopwatch 2**.

The project was written as a practical assignment for a mobile test automation course.

## Stack

- Java 21
- Maven
- Appium 10.1.1 (UiAutomator2)
- TestNG 7.10
- Allure 2.29 (reports)
- Page Object Model

## Prerequisites

1. **JDK 21** — check with `java -version`.
2. **Maven** — check with `mvn -v`.
3. **Android SDK** with `ANDROID_HOME` configured.
4. **Android emulator** or a physical device connected via `adb devices`.
   Tests are configured for a device running Android 16 (can be changed in `config.properties`).
5. **Node.js + Appium 2.x** installed globally:
   ```
   npm install -g appium
   appium driver install uiautomator2
   ```
   You don't need to start the Appium server manually — the tests spin it up automatically.
6. **Allure CLI** (for viewing reports):
   ```
   brew install allure
   ```


## Project structure

```
MobileAppTestProject/
├── docs/
│   ├── images/
│   │   └── test-run.png         — screenshot of a successful test execution
│   └── test-plan.md              — test plan (11 scenarios)
├── src/
│   ├── main/
│   │   ├── java/com/stopwatch/
│   │   │   ├── config/           — reads config.properties from classpath
│   │   │   ├── driver/           — AndroidDriver factory
│   │   │   ├── pages/            — Page Object (MainPage)
│   │   │   └── utils/            — gestures, color utils, timer parsing & custom waits
│   │   └── resources/
│   │       └── config.properties — platform, device and appium settings
│   └── test/
│       ├── java/com/stopwatch/tests/
│       │   ├── BaseTest.java
│       │   ├── DrawerTest.java
│       │   ├── NegativeTest.java
│       │   ├── SmokeTest.java
│       │   └── TimerTest.java
│       └── resources/
│           └── apps/SimpleStopwatch.apk
│           └── categories.json   — Allure error categories setup
├── testng.xml                    — TestNG test suite configuration
└── pom.xml
```

## Architecture & Design Patterns

The project follows standard test automation best practices to ensure maintainability, scalability, and clean code separation.

### Core Architecture & Patterns
* **Page Object Model (POM):** Page elements and actions are encapsulated in the `pages` package, separating test logic from UI locators and low-level interactions.
* **Driver Factory Pattern:** `DriverManager` isolates driver creation, capability configuration, and cleanup logic from the test lifecycle.
* **Utility Classes:** Common functionalities (gestures, color assertions, custom wait logic, and timer parsing) are extracted into static helpers inside `utils`.

### Test Lifecycle Management
1. **Setup (`@BeforeClass` / `@BeforeMethod`):** `BaseTest` initializes the `AndroidDriver` instance via `DriverManager` using properties from `config.properties`.
2. **Execution:** Test methods execute actions via Page Objects, perform checks, and use `TimerUtils` for necessary synchronization.
3. **Reporting & Cleanup (`@AfterMethod` / `@AfterClass`):** `BaseTest` attaches a failure screenshot to the Allure report if a test fails, and then safely terminates the driver session via `driver.quit()`.

### Project Components
* **[`docs/`](docs/)** — Project documentation, including the test plan, and execution screenshots.
* **[`src/main/java/com/stopwatch/config/`](src/main/java/com/stopwatch/config/)** — Reads and parses configuration settings.
* **[`src/main/java/com/stopwatch/driver/`](src/main/java/com/stopwatch/driver/)** — Controls `AndroidDriver` instantiation and options.
* **[`src/main/java/com/stopwatch/pages/`](src/main/java/com/stopwatch/pages/)** — Page Objects containing UI elements and user interactions.
* **[`src/main/java/com/stopwatch/utils/`](src/main/java/com/stopwatch/utils/)** — Helper utilities for gestures, color verification, custom waits (`TimerUtils`), and string parsing.
* **[`src/test/java/com/stopwatch/tests/`](src/test/java/com/stopwatch/tests/)** — Test suites categorized by feature (`TimerTest`, `DrawerTest`, etc.) and `BaseTest`.
* **[`src/test/resources/`](src/test/resources/)** — Mobile application binary (`.apk`) and environment configuration files.

Test classes are split by feature:

- `SmokeTest` — basic app launch
- `TimerTest` — start / pause / reset
- `DrawerTest` — side drawer, background color, theme, Terms & Conditions
- `NegativeTest` — negative and edge cases

## Configuration

Everything environment-specific lives in `src/main/resources/config.properties`:

```
appium.url=http://127.0.0.1:4723
platform.name=Android
platform.version=16
device.name=Pixel_4a
automation.name=UiAutomator2
app.path=src/test/resources/apps/SimpleStopwatch.apk
```

Before running the tests, make sure `platform.version` and `device.name` match what `adb devices` and `adb shell getprop ro.build.version.release` show.

## Running tests

Make sure the emulator is running, then:

```
mvn clean test
```

Run a single class:

```
mvn test -Dtest=TimerTest
```

Run a single test:

```
mvn test -Dtest=TimerTest#timerStartsOnTap
```

## Test Execution Results

Here is an example of a successful automated test suite execution:

![Successful Test Run](docs/images/test-run.png)

## Allure report

After `mvn test` raw results appear in `target/allure-results/`. To open the HTML report:

```
allure serve target/allure-results
```

The command starts a local server and opens the report in the browser.

What the report shows:

- `@Step` annotations on Page Object methods → every tap / long-press / openDrawer is a separate step with its duration
- On test failure a screenshot of the current screen is attached automatically

Alternative via the Maven plugin:

```
mvn allure:serve
```

### Key Report Features

* **Step Breakdown:** `@Step` annotations on Page Object methods trace every action and its duration.
* **Automatic Failure Attachments:** Screenshots are automatically captured and attached if a test fails.
* **Environment Widget:** Displays OS, Java version, device details, and Appium driver engine (dynamically generated via `environment.properties`).
* **Defect Categories:** Failure reasons are grouped into custom logical buckets (e.g., *Assertion Failures*, *Element Search Failures*, *Timeout Exceptions*) driven by `categories.json`.