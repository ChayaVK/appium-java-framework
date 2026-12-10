#!/bin/bash
# Used by GitHub Actions inside the emulator step: prints the set-up checks, then runs the guide's Android programs.
adb wait-for-device
adb shell settings put global hide_error_dialogs 1
adb shell input keyevent KEYCODE_HOME
sleep 5
strip() { sed 's/\x1b\[[0-9;]*m//g'; }
echo "===OUT versions"; java -version 2>&1; node -v; appium -v; echo "===END versions"
echo "===OUT driver-list"; appium driver list --installed 2>&1 | strip; echo "===END driver-list"
echo "===OUT adb-devices"; adb devices; echo "===END adb-devices"
echo "===OUT doctor"; appium driver doctor uiautomator2 2>&1 | strip; echo "===END doctor"
echo "===OUT adb-install"; adb install guide/appium-basics/apps/QAMadeEasyShop.apk; echo "===END adb-install"
echo "===OUT pm-list"; adb shell pm list packages | grep qamadeeasy; echo "===END pm-list"
appium --allow-insecure="uiautomator2:chromedriver_autodownload" --log appium.log > /dev/null 2>&1 &
sleep 8
echo "===OUT server-status"; curl -s http://127.0.0.1:4723/status; echo; echo "===END server-status"
if [ -f guide/ci-only-parallel ]; then
  # Part 3's parallel demo needs a second emulator, from the same virtual device, on port 5556
  EMULATOR="$ANDROID_HOME/emulator/emulator"; AVD=$("$EMULATOR" -list-avds | head -1)
  echo "Starting a second emulator from $AVD on port 5556"
  nohup "$EMULATOR" -avd "$AVD" -port 5556 -read-only -no-window -gpu swiftshader_indirect \
    -noaudio -no-boot-anim -no-snapshot > emulator2.log 2>&1 &
  timeout 300 adb -s emulator-5556 wait-for-device
  for i in $(seq 1 60); do
    [ "$(adb -s emulator-5556 shell getprop sys.boot_completed 2>/dev/null | tr -d '\r')" = "1" ] && break
    sleep 5
  done
  adb -s emulator-5556 shell settings put global hide_error_dialogs 1
  echo "===OUT p3-devices"; adb devices; echo "===END p3-devices"
  tail -20 emulator2.log
  ./guide/run-testng.sh "onebyone|-Dsuite=one-by-one.xml" "parallel|-Dsuite=parallel.xml"
  exit 0
fi
[ -f guide/ci-only-testng ] || ./guide/run-mains.sh com.qamadeeasy.appium.ch03.FirstAndroidScript com.qamadeeasy.appium.ch03.SafeScript \
  com.qamadeeasy.appium.ch04.AndroidLocators com.qamadeeasy.appium.ch04.ProductButtons \
  com.qamadeeasy.appium.ch05.ReadElements com.qamadeeasy.appium.ch05.FormsPlayground \
  com.qamadeeasy.appium.ch06.WaitProblem com.qamadeeasy.appium.ch06.ImplicitWaitDemo \
  com.qamadeeasy.appium.ch06.ExplicitWaitDemo com.qamadeeasy.appium.ch06.FluentWaitDemo \
  com.qamadeeasy.appium.ch07.AndroidGestures com.qamadeeasy.appium.ch07.FingerActions \
  com.qamadeeasy.appium.ch07.AndroidScroll com.qamadeeasy.appium.ch08.AndroidAlerts \
  com.qamadeeasy.appium.ch09.AndroidAppCommands com.qamadeeasy.appium.ch10.AndroidWebView
[ -f guide/ci-only-parallel ] || ./guide/run-testng.sh "first|-Dtest=FirstTest" "login|-Dtest=LoginTest" \
  "lifecycle|-Dsuite=lifecycle.xml" "hard|-Dtest=HardAssertTest" "soft|-Dtest=SoftAssertTest" \
  "attrs|-Dtest=AttributesTest" "depends|-Dtest=DependsTest" "suite|" \
  "packages|-Dsuite=packages.xml" "smoke|-Dsuite=smoke.xml" "regression|-Dsuite=regression.xml" \
  "groupscli|-Dtest=GroupsTest -Dgroups=smoke" "dp|-Dtest=DataProviderTest" \
  "logindata|-Dtest=LoginDataTest" "csv|-Dtest=SearchCsvTest" "listeners|-Dsuite=listeners.xml" \
  "retry|-Dtest=RetryTest" "retryall|-Dsuite=retry.xml" "shop|-Dsuite=shop-suite.xml" \
  "shopsmoke|-Dsuite=shop-suite.xml -Dgroups=smoke"
