# QAMadeEasy Appium Java Framework

A cross-platform mobile test framework for the **QAMadeEasy Shop** practice app:
Appium + Java + TestNG + Cucumber, with page objects, a driver factory, config overrides,
JSON test data, Log4j2 logs, an Extent report, screenshots and page source of every failure,
retries, parallel devices, cloud device farms, GitHub Actions and Jenkins.
The same tests run on an **Android emulator** and an **iPhone simulator**.

Parts 4, 5 and 6 of the QAMadeEasy Appium with Java learning guide explain every file.

## What you need

| For | Install |
| Everything | JDK 17 or newer, Maven, Node.js 22, Appium 3 (`npm install -g appium`) |
| Android | Android Studio with an emulator (Pixel 6, API 34), `appium driver install uiautomator2` |
| iOS (Mac only) | Xcode with the iPhone 16 simulator, `appium driver install xcuitest` |

## Set up

1. Put the practice app in the `apps` folder: `QAMadeEasyShop.apk` (Android) and, on a Mac,
   `QAMadeEasyShop.app` (unzip `QAMadeEasyShop.app.zip`).
2. Start the emulator (or the simulator).
3. Start the Appium server in its own terminal: `appium`

## Run

| Goal | Command |
| Full regression on Android | `mvn clean test` |
| Smoke tests only | `mvn clean test -Dsuite=smoke.xml` |
| iPhone simulator | `mvn clean test -Dplatform=ios` |
| Two emulators at once | `mvn clean test -Dsuite=parallel.xml` |
| Cucumber scenarios | `mvn clean test -Dsuite=cucumber.xml` |
| One class | `mvn clean test -Dtest=CartTests` |
| A failure on purpose (to see the report) | `mvn clean test -Dsuite=demo.xml` |

Any setting in `src/test/resources/config.properties` can be overridden with `-Dkey=value`
or an environment variable (`appium.url` → `APPIUM_URL`).

## Results

| File | Shows |
| `reports/ExtentReport.html` | every test with its steps, and a screenshot for each failure |
| `screenshots/` | a PNG and the page source XML of each failure |
| `logs/test-run.log` | every step, with times and thread names |
| `target/cucumber/report.html` | the Cucumber report |

## CI

- `.github/workflows/mobile-tests.yml`: the Android job runs on every push and pull request;
  the iOS job runs from **Actions → Mobile tests → Run workflow**.
  Create a release named `app-latest` with `QAMadeEasyShop.apk` and
  `QAMadeEasyShop.app.zip` attached, so the workflow can download the app.
- `Jenkinsfile`: a Jenkins pipeline for an agent with Java, Maven, Appium and an emulator.
