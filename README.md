# QAMadeEasy Appium + Java Framework

Mobile test automation for the **QAMadeEasy Shop** practice app, on **Android and iOS**, with one code base.

| Folder | What it holds |
|---|---|
| `framework/` | The Maven + TestNG + Appium Java framework (page objects, config, data, reports) |
| `app/` | Source code of the QAMadeEasy Shop practice app (React Native) |
| `.github/workflows/` | GitHub Actions: build the app, run the tests on an Android emulator and an iPhone simulator |
| `Jenkinsfile` | The same test run as a Jenkins pipeline |

## Run the tests

1. Start an Android emulator (or boot an iPhone simulator on a Mac).
2. Put the app in `framework/apps/` (`QAMadeEasyShop.apk` for Android, `QAMadeEasyShop.app` for iOS).
3. Start the Appium server: `appium`
4. In another terminal:

```
cd framework
mvn test                          # Android, full regression
mvn test -Dsuite=smoke.xml        # Android, smoke tests only
mvn test -Dplatform=ios           # iOS
```

The HTML report is written to `framework/reports/ExtentReport.html`.
