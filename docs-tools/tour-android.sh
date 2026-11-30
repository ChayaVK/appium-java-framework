#!/bin/bash
# Docs only. Runs inside the emulator step: screen tour, smoke suite (for the report), then Appium Inspector pictures.
adb wait-for-device
adb shell settings put global hide_error_dialogs 1
adb shell am broadcast -a android.intent.action.CLOSE_SYSTEM_DIALOGS > /dev/null
adb shell input keyevent KEYCODE_HOME
sleep 5
appium --log appium.log --use-plugins=inspector --allow-cors > /dev/null 2>&1 &
sleep 10
mvn -B test -Dplatform=android -Dsuite=tour.xml | tail -40
mvn -B test -Dplatform=android -Dsuite=smoke.xml > tour/android_smoke_console.txt 2>&1; tail -30 tour/android_smoke_console.txt
cp -r reports tour/android_reports || true
node ../docs-tools/report.mjs "$(pwd)/reports/ExtentReport.html" tour/report || true
# Inspector pictures: the script fills in the capabilities and starts the session itself
mkdir -p $HOME/apps && cp apps/QAMadeEasyShop.apk $HOME/apps/
node ../docs-tools/inspector.mjs tour/inspector "$HOME/apps/QAMadeEasyShop.apk" || true
