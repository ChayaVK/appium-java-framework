#!/bin/bash
# Runs inside the emulator step of GitHub Actions: every command and Java snippet from the
# Appium Java Interview Series, on the QAMadeEasy Shop practice app.
set -u
APK=apps/QAMadeEasyShop.apk
PKG=com.qamadeeasy.shop
FAILED=0
step() { echo; echo "################ $*"; }
check() { if [ $? -ne 0 ]; then echo "!!!!! FAILED: $*"; FAILED=1; fi; }

adb wait-for-device
adb shell settings put global hide_error_dialogs 1
adb shell am broadcast -a android.intent.action.CLOSE_SYSTEM_DIALOGS > /dev/null
adb shell input keyevent KEYCODE_HOME
adb install -r $APK > /dev/null

step "Episode 39: turn off the system animations"
adb shell settings put global window_animation_scale 0;     check ep39
adb shell settings put global transition_animation_scale 0; check ep39
adb shell settings put global animator_duration_scale 0;    check ep39

step "Episode 19: everyday adb commands"
adb devices;                                   check ep19-devices
adb install -r $APK;                           check ep19-install
adb shell pm clear $PKG;                       check ep19-pm-clear
adb logcat -c;                                 check ep19-logcat-clear
timeout 5 adb logcat '*:E' > errors.log;       echo "error lines saved: $(wc -l < errors.log)"
adb exec-out screencap -p > checkout.png;      check ep19-screencap; file checkout.png
adb shell monkey -p $PKG -c android.intent.category.LAUNCHER 1 > /dev/null; sleep 4
adb shell screenrecord --time-limit 3 /sdcard/bug.mp4; check ep19-screenrecord
adb shell ls -l /sdcard/bug.mp4;               check ep19-recording-file
adb shell input text "Asha";                   check ep19-input-text
adb shell svc wifi disable;                    check ep19-wifi-off
adb shell svc wifi enable
adb shell cmd connectivity airplane-mode enable;  check ep19-airplane-on
adb shell settings get global airplane_mode_on
adb shell cmd connectivity airplane-mode disable
adb uninstall $PKG;                            check ep19-uninstall
adb install $APK > /dev/null;                  check reinstall

step "Episode 18: measure a cold start"
adb shell am force-stop $PKG;                                  check ep18-force-stop
adb shell am start -W -n $PKG/.MainActivity | tee start.txt;   check ep18-start
grep -E "LaunchState|TotalTime" start.txt || FAILED=1

step "Episode 12: fake the emulator's location (longitude first)"
adb emu geo fix 77.5946 12.9716;               check ep12-geo
sleep 3; adb shell dumpsys location | grep -m2 -iE "12\.97|77\.59" || echo "(location not listed yet)"

step "Episode 36: send an SMS to the emulator"
adb emu sms send 5551234 "Your OTP is 482913"; check ep36-sms
sleep 5; adb shell content query --uri content://sms/inbox --projection address:body | head -3

step "Episode 47: the same login flow in Maestro"
export PATH="$HOME/.maestro/bin:$PATH"
if command -v maestro > /dev/null; then
  maestro test ci/login-flow.yaml;             check ep47-maestro
else
  echo "Maestro not installed"; FAILED=1
fi
adb shell am force-stop $PKG

step "Episode 37: one-time fingerprint set-up on the emulator"
if python3 ci/enroll_fingerprint.py; then ENROLLED=true; else ENROLLED=false; FAILED=1; fi
adb shell input keyevent KEYCODE_HOME

step "Episode 35: skip Chrome's first-run screens on the test emulator"
adb shell 'echo "chrome --disable-fre --no-default-browser-check --no-first-run" > /data/local/tmp/chrome-command-line'
adb shell am set-debug-app --persistent com.android.chrome
adb shell pm list packages | grep -i chrome || echo "(Chrome not installed on this image)"

step "Episodes 24, 25, 38: Appium with the images plugin"
appium driver doctor uiautomator2 2>&1 | tail -15
appium --log appium.log --use-plugins=images --allow-insecure uiautomator2:chromedriver_autodownload > /dev/null 2>&1 &
sleep 8

step "Java code from the episodes"
adb logcat -c
mvn -B test -Dsuite=android.xml -Dudid=emulator-5554 -Dfingerprint.enrolled=$ENROLLED; check java-tests
adb logcat -d | grep -i "Deep link received" | tail -5

step "Episode 42: two emulators in parallel"
EMULATOR="$ANDROID_HOME/emulator/emulator"
AVD=$("$EMULATOR" -list-avds | head -1)
nohup "$EMULATOR" -avd "$AVD" -port 5556 -read-only -no-window -gpu swiftshader_indirect -noaudio -no-boot-anim -no-snapshot > emulator2.log 2>&1 &
timeout 300 adb -s emulator-5556 wait-for-device
for i in $(seq 1 60); do
  [ "$(adb -s emulator-5556 shell getprop sys.boot_completed 2>/dev/null | tr -d '\r')" = "1" ] && break
  sleep 5
done
adb -s emulator-5556 shell settings put global hide_error_dialogs 1
adb devices
mvn -B test -Dsuite=parallel.xml;               check ep42-parallel

echo; echo "################ Done. Failed steps: $FAILED"
exit $FAILED
