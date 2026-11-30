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
# Inspector: start a session ourselves, then attach the Inspector to it
APK=$(pwd)/apps/QAMadeEasyShop.apk
curl -s -X POST http://127.0.0.1:4723/session -H 'Content-Type: application/json' -d "{\"capabilities\":{\"alwaysMatch\":{\"platformName\":\"Android\",\"appium:automationName\":\"UiAutomator2\",\"appium:app\":\"$APK\",\"appium:appPackage\":\"com.qamadeeasy.shop\",\"appium:appActivity\":\".MainActivity\",\"appium:newCommandTimeout\":600}}}" | head -c 300; echo
sleep 8
node ../docs-tools/inspector.mjs tour/inspector || true
