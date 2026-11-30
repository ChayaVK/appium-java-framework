# QAMadeEasy Appium + Java

Mobile test automation for the **QAMadeEasy Shop** practice app, on **Android and iOS**, with one code base.

| Folder | What it holds |
|---|---|
| `learning/` | Small tests for each chapter of the Complete Guide (Chapters 5 to 10) |
| `framework/` | The Maven + TestNG + Appium Java framework: page objects, config, JSON data, reports, suites |
| `.github/workflows/` | GitHub Actions: the tests on an Android emulator and an iPhone simulator, and an optional app build |
| `Jenkinsfile` | The same test run as a Jenkins pipeline |
| `app/` | Source code of the QAMadeEasy Shop practice app (React Native). You do not need it to test |

## Before you start

Install JDK 17+, Node.js LTS, Appium 3 (`npm install -g appium@3`) and the drivers
(`appium driver install uiautomator2`, and on a Mac `appium driver install xcuitest`).
The Complete Guide, Chapters 2 and 3, shows every step.

Put the app files in the `apps` folder of the project you run:
`QAMadeEasyShop.apk` (Android) and `QAMadeEasyShop.app` (iOS, unzipped from `QAMadeEasyShop.app.zip`).

## Run the learning tests

```
appium --allow-insecure uiautomator2:chromedriver_autodownload
cd learning
mvn test -Dsuite=android.xml      # every learning test on Android
mvn test -Dsuite=ios.xml          # every learning test on iOS (Mac)
```

## Run the framework

```
appium --allow-insecure uiautomator2:chromedriver_autodownload
cd framework
mvn test                          # Android, full regression (50 tests)
mvn test -Dsuite=smoke.xml        # Android, smoke tests only
mvn test -Dplatform=ios           # iOS
```

The HTML report is written to `framework/reports/ExtentReport.html`;
failure screenshots and page sources go to `framework/screenshots/`.

The `--allow-insecure` option lets Appium download the Chromedriver that the web view test needs on Android.
