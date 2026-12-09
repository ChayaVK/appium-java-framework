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

# parallel.xml needs a second emulator:
# start another copy of the same virtual device on port 5556
if [ "$SUITE" = "parallel.xml" ]; then
  EMULATOR="$ANDROID_HOME/emulator/emulator"
  AVD=$("$EMULATOR" -list-avds | head -1)
  echo "Starting a second emulator from $AVD on port 5556"
  nohup "$EMULATOR" -avd "$AVD" -port 5556 -read-only -no-window \
    -gpu swiftshader_indirect -noaudio -no-boot-anim -no-snapshot > emulator2.log 2>&1 &
  timeout 300 adb -s emulator-5556 wait-for-device
  for i in $(seq 1 60); do
    BOOTED=$(adb -s emulator-5556 shell getprop sys.boot_completed 2>/dev/null | tr -d '\r')
    [ "$BOOTED" = "1" ] && break
    sleep 5
  done
  adb -s emulator-5556 shell settings put global hide_error_dialogs 1
  adb devices
fi

appium --log appium.log --allow-insecure uiautomator2:chromedriver_autodownload \
  > /dev/null 2>&1 &
sleep 8
# The ===OUT / ===END lines mark the run's output, so the learning guide can quote it
echo "===OUT fw-android-${SUITE%.xml}"
echo "\$ mvn test -Dplatform=android -Dsuite=$SUITE"
mvn -B test -Dplatform=android -Dsuite="$SUITE" -Dprint.pagesource="$DEBUG"
STATUS=$?
echo "===END fw-android-${SUITE%.xml}"
if [ "$DEBUG" = "true" ]; then
  echo "----- device log (app and React Native lines) -----"
  adb -s emulator-5554 logcat -d -t 400 \
    | grep -i -E "ReactNative|AndroidRuntime|qamadeeasy" | tail -120
  echo "----- end of appium.log -----"
  tail -80 appium.log
fi
exit $STATUS
