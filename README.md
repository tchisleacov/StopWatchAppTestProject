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
│   └── test-plan.md              — test plan (11 scenarios)
├── src/test/
│   ├── java/com/stopwatch/
│   │   ├── config/               — reads config.properties
│   │   ├── driver/               — AndroidDriver factory
│   │   ├── pages/                — Page Object (MainPage)
│   │   ├── tests/                — test classes + BaseTest
│   │   └── utils/                — gestures, color utils, timer parsing
│   └── resources/
│       ├── apps/SimpleStopwatch.apk
│       └── config.properties     — platform, device and appium settings
└── pom.xml
```

Test classes are split by feature:

- `SmokeTest` — basic app launch
- `TimerTest` — start / pause / reset
- `DrawerTest` — side drawer, background color, theme, Terms & Conditions
- `NegativeTest` — negative and edge cases

## Configuration

Everything environment-specific lives in `src/test/resources/config.properties`:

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
