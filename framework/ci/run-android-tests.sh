#!/bin/bash
# Used by GitHub Actions inside the emulator step: start Appium, run the tests, keep logs.
# Arguments: <suite file> <debug true|false>
SUITE=${1:-regression.xml}
DEBUG=${2:-false}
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
