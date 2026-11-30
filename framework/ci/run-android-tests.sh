#!/bin/bash
# Used by GitHub Actions inside the emulator step: start Appium, run the tests, keep logs.
# Arguments: <suite file> <debug true|false>
SUITE=${1:-regression.xml}
DEBUG=${2:-false}
# Emulators in CI are slow, and Android sometimes shows "<app> isn't responding" pop-ups.
# Hide those system error pop-ups and close any already open, so they cannot cover the app.
adb wait-for-device
adb shell settings put global hide_error_dialogs 1
adb shell am broadcast -a android.intent.action.CLOSE_SYSTEM_DIALOGS > /dev/null
adb shell input keyevent KEYCODE_HOME
sleep 5
appium --log appium.log --allow-insecure uiautomator2:chromedriver_autodownload > /dev/null 2>&1 &
sleep 8
mvn -B test -Dplatform=android -Dsuite="$SUITE" -Dprint.pagesource="$DEBUG"
STATUS=$?
if [ "$DEBUG" = "true" ]; then
  echo "----- device log (app and React Native lines) -----"
  adb logcat -d -t 400 | grep -i -E "ReactNative|AndroidRuntime|qamadeeasy" | tail -120
  echo "----- end of appium.log -----"
  tail -80 appium.log
fi
exit $STATUS
