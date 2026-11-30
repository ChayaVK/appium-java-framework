#!/bin/bash
# Docs only: runs the repository's Jenkinsfile in a throwaway Jenkins on the GitHub runner, against the emulator.
set -x
REPO=$(cd .. && pwd)
# Jenkins checks out branch main from a local Git repository; the CI checkout is shallow, so make a plain copy
rm -rf $HOME/src && cp -r "$REPO" $HOME/src && rm -rf $HOME/src/.git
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
curl -s "http://localhost:8080/job/appium-tests/1/testReport/api/json?tree=passCount,failCount,skipCount"; echo
tail -30 $HOME/jenkins.log
