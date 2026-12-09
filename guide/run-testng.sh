#!/bin/bash
# Runs testng-basics suites. Each argument is  key|maven arguments
# Output of each run is printed between ===OUT p3-key and ===END p3-key markers.
cd "$(dirname "$0")/testng-basics" || exit 1
mkdir -p apps && cp -R ../appium-basics/apps/QAMadeEasyShop.* apps/ 2>/dev/null
mvn -B -q test-compile -Dsuite=testng.xml || exit 1
for run in "$@"; do
  key=${run%%|*}; args=${run#*|}
  echo "===OUT p3-$key"
  echo "\$ mvn test $args"
  # stop a run that hangs after 15 minutes (perl works on both Linux and macOS)
  perl -e 'alarm shift; exec @ARGV' 900 mvn -B test $args 2>&1
  rc=$?
  mkdir -p ../testng-reports
  cp target/surefire-reports/emailable-report.html "../testng-reports/$key.html" 2>/dev/null
  cp screenshots/*.png ../testng-reports/ 2>/dev/null
  echo "===END p3-$key rc=$rc"
  # also print the HTML report and any screenshots into the log, so the guide can show them
  echo "===OUT html-$key"; cat target/surefire-reports/emailable-report.html 2>/dev/null; echo "===END html-$key"
  for png in screenshots/*.png; do
    [ -f "$png" ] && { echo "===OUT png-$key-$(basename "$png" .png)"; base64 < "$png" | tr -d '\n'; echo; echo "===END png-$key"; }
  done
  rm -rf screenshots
done
