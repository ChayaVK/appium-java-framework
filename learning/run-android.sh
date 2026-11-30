#!/bin/bash
# Used by GitHub Actions inside the emulator step.
adb wait-for-device
adb shell settings put global hide_error_dialogs 1
adb shell am broadcast -a android.intent.action.CLOSE_SYSTEM_DIALOGS > /dev/null
adb shell input keyevent KEYCODE_HOME
sleep 5
# chromedriver_autodownload lets Appium fetch the right Chromedriver for the web view (Chapter 9)
appium --log appium.log --allow-insecure uiautomator2:chromedriver_autodownload > /dev/null 2>&1 &
sleep 8
# Chapter 5's first test on its own, then every learning test
mvn -B test -Dtest=FirstAndroidTest
mvn -B test -Dsuite=android.xml
# Chapter 10's smoke suite (only the smoke group)
mvn -B test -Dsuite=smoke.xml
