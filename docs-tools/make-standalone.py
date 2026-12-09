"""Writes the framework's own copies of the CI files, for when the framework folder is
the root of a repository (as in the learning package's zip).
The repository's files run the framework from a 'framework' sub-folder; these copies
are the same steps without that folder name, and without the guide-only print steps.
Run from the repository root:  python3 docs-tools/make-standalone.py
"""
import re

src = open('.github/workflows/mobile-tests.yml').read()
# drop the guide-only steps and output markers
src = re.sub(r'      # #region guide-(android|ios)\n.*?      # #endregion\n', '', src, flags=re.S)
lines = []
for line in src.split('\n'):
    if '===OUT' in line or '===END' in line or 'echo "\\$ mvn test' in line:
        continue
    lines.append(line)
out = '\n'.join(lines)
out = out.replace("""  push:
    paths:
      - 'framework/**'
      - '.github/workflows/mobile-tests.yml'
""", """  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]
""")
out = out.replace("      github.event_name == 'push' ||\n", "      github.event_name != 'workflow_dispatch' ||\n")
out = out.replace("""    defaults:
      run:
        working-directory: framework
""", '')
out = out.replace("        working-directory: .\n", '')
out = out.replace("          working-directory: framework\n", '')
out = out.replace('            framework/', '            ')
out = out.replace('../docs-tools/guide-run-android.sh', './ci/run-android-tests.sh')
out = out.replace('# The practice app is downloaded from the "app-latest" release (see build-app.yml).',
                  '# The practice app is downloaded from a release of this repository named\n'
                  '# "app-latest" (create it once and attach the app files, see Part 5).')
assert 'framework' not in out.replace('framework.', ''), [l for l in out.split('\n') if 'framework' in l]
open('framework/.github/workflows/mobile-tests.yml', 'w').write(out)

jf = open('Jenkinsfile').read()
jf = jf.replace("framework/apps", "apps")
jf = jf.replace("""                dir('framework') {
                    // Appium starts in the same step as the tests: Jenkins
                    // stops background processes when their step ends.
                    sh \"\"\"
                        appium --log appium.log \\$APPIUM_FLAGS > /dev/null 2>&1 &
                        sleep 8
                        mvn -B test -Dplatform=${params.PLATFORM} -Dsuite=${params.SUITE}
                    \"\"\"
                }""", """                // Appium starts in the same step as the tests: Jenkins
                // stops background processes when their step ends.
                sh \"\"\"
                    appium --log appium.log \\$APPIUM_FLAGS > /dev/null 2>&1 &
                    sleep 8
                    mvn -B test -Dplatform=${params.PLATFORM} -Dsuite=${params.SUITE}
                \"\"\"""")
jf = jf.replace("framework/target/", "target/").replace("'framework/reports/**, framework/screenshots/**, ' +\n                           'framework/logs/**, framework/appium.log'",
                "'reports/**, screenshots/**, logs/**, appium.log'")
assert 'framework/' not in jf, [l for l in jf.split('\n') if 'framework/' in l]
open('framework/Jenkinsfile', 'w').write(jf)
print('ok')
