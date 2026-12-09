#!/bin/bash
# Compiles appium-basics and runs the main() programs given as arguments.
# Each program's output is printed between ===OUT Name and ===END Name markers.
cd "$(dirname "$0")/appium-basics" || exit 1
mvn -B -q test-compile dependency:build-classpath -Dmdep.outputFile=cp.txt || exit 1
CP="target/test-classes:$(cat cp.txt)"
for cls in "$@"; do
  name=${cls##*.}
  echo "===OUT $name"
  T=""; command -v timeout >/dev/null && T="timeout 600"; $T java -cp "$CP" "$cls" 2>&1 | grep -vE '^SLF4J|^WARNING: (Unable|A terminally)|^[A-Z][a-z]{2} [0-9]{2}, [0-9]{4}|^INFO: |^ERROR +\| '
  echo "===END $name rc=${PIPESTATUS[0]}"
done
