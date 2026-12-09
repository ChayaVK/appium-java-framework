#!/bin/bash
# Docs only: runs ci/run-android-tests.sh and marks its output with ===OUT / ===END lines,
# so the learning guide can quote it from the job log. Run from the framework folder.
SUITE=${1:-regression.xml}
echo "===OUT fw-android-${SUITE%.xml}"
echo "\$ mvn test -Dplatform=android -Dsuite=$SUITE ${*:3}"
./ci/run-android-tests.sh "$@"
STATUS=$?
echo "===END fw-android-${SUITE%.xml}"
exit $STATUS
