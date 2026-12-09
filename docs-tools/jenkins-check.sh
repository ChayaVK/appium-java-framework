#!/bin/bash
# Docs only: runs the repository's Jenkinsfile in a throwaway Jenkins on the GitHub runner, against the emulator.
set -x
REPO=$(cd .. && pwd)
# Jenkins checks out branch main from a local Git repository; the CI checkout is shallow, so make a plain copy
# The framework folder becomes the repository root, as in the learning package's zip,
# so this checks the framework's own Jenkinsfile (framework/Jenkinsfile)
rm -rf $HOME/src && cp -r "$REPO/framework" $HOME/src && rm -rf $HOME/src/.git
git -C $HOME/src init -q -b main && git -C $HOME/src add -A && git -C $HOME/src -c user.email=ci@example.com -c user.name=ci commit -qm "source"
SRC=$HOME/src
JH=$HOME/jenkins_home; mkdir -p $JH/init.groovy.d
adb shell settings put global hide_error_dialogs 1
sudo mkdir -p /opt/qamadeeasy/apps && sudo cp apps/QAMadeEasyShop.apk /opt/qamadeeasy/apps/ && sudo chmod -R a+r /opt/qamadeeasy
curl -sSL -o $HOME/jenkins.war https://get.jenkins.io/war-stable/latest/jenkins.war
curl -sSL -o $HOME/pm.jar https://github.com/jenkinsci/plugin-installation-manager-tool/releases/download/2.13.2/jenkins-plugin-manager-2.13.2.jar
java -jar $HOME/pm.jar --war $HOME/jenkins.war --plugin-download-directory $JH/plugins --plugins workflow-aggregator git junit pipeline-model-definition > /dev/null
cat > $JH/init.groovy.d/job.groovy <<GROOVY
import jenkins.model.*
import org.jenkinsci.plugins.workflow.job.WorkflowJob
import org.jenkinsci.plugins.workflow.cps.CpsScmFlowDefinition
import hudson.plugins.git.*
def j = Jenkins.get()
j.setAuthorizationStrategy(new hudson.security.AuthorizationStrategy.Unsecured())
j.setCrumbIssuer(null)
j.setNumExecutors(1)
def job = j.createProject(WorkflowJob, 'appium-tests')
def scm = new GitSCM(GitSCM.createRepoList('file://$SRC', null), [new BranchSpec('*/main')], null, null, [])
job.setDefinition(new CpsScmFlowDefinition(scm, 'Jenkinsfile'))
j.save()
GROOVY
export JENKINS_HOME=$JH
nohup java -Djenkins.install.runSetupWizard=false -Dhudson.plugins.git.GitSCM.ALLOW_LOCAL_CHECKOUT=true -jar $HOME/jenkins.war --httpPort=8080 > $HOME/jenkins.log 2>&1 &
for i in $(seq 1 60); do curl -s -o /dev/null -w "%{http_code}" http://localhost:8080/job/appium-tests/ | grep -q 200 && break; sleep 5; done
# First build: Jenkins reads the parameters and runs with the defaults (android, regression.xml)
curl -s -X POST http://localhost:8080/job/appium-tests/build
sleep 20
for i in $(seq 1 120); do
  R=$(curl -s http://localhost:8080/job/appium-tests/1/api/json | python3 -c "import sys,json; d=json.load(sys.stdin); print(d.get('result'))" 2>/dev/null)
  [ -n "$R" ] && [ "$R" != "None" ] && break
  sleep 15
done
echo "JENKINS BUILD RESULT: $R"
curl -s http://localhost:8080/job/appium-tests/1/consoleText > jenkins-console.txt
grep -v "^\s*$" jenkins-console.txt | grep -v "Download" | tail -150
set +x
echo "===OUT jenkins-console"; cat jenkins-console.txt; echo "===END jenkins-console"
# Screenshots of Jenkins pages for the learning guide
for page in "job/appium-tests/" "job/appium-tests/1/" "job/appium-tests/1/testReport/"; do
  name=$(echo "$page" | tr '/' '-' | sed 's/-$//')
  google-chrome --headless=new --disable-gpu --no-sandbox --hide-scrollbars \
    --window-size=1400,900 --screenshot=$HOME/shot.png "http://localhost:8080/$page" 2>/dev/null
  echo "===OUT png-jenkins-$name"; base64 < $HOME/shot.png | tr -d '\n'; echo; echo "===END png-jenkins"
done
set -x
curl -s "http://localhost:8080/job/appium-tests/1/testReport/api/json?tree=passCount,failCount,skipCount"; echo
tail -30 $HOME/jenkins.log
