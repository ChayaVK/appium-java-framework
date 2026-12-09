#!/bin/bash
# Docs only: runs ci/run-android-tests.sh and marks its output with ===OUT / ===END lines,
# so the learning guide can quote it from the job log. Run from the framework folder.
# With the Cucumber @demo tag, it then also runs cucumber-rerun.xml (the failed scenarios).
SUITE=${1:-regression.xml}
echo "===OUT fw-android-${SUITE%.xml}"
echo "\$ mvn test -Dplatform=android -Dsuite=$SUITE ${*:3}"
./ci/run-android-tests.sh "$@"
STATUS=$?
echo "===END fw-android-${SUITE%.xml}"
if [[ "$*" == *@demo* ]]; then
  echo "===OUT fw-android-rerun-file"; cat target/cucumber/rerun.txt; echo "===END fw-android-rerun-file"
  echo "===OUT fw-android-cucumber-rerun"
  echo "\$ mvn test -Dplatform=android -Dsuite=cucumber-rerun.xml"
  mvn -B test -Dplatform=android -Dsuite=cucumber-rerun.xml
  echo "===END fw-android-cucumber-rerun"
fi
exit $STATUS
