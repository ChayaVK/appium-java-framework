// Jenkins pipeline for the QAMadeEasy Appium framework.
// The Jenkins agent must have: JDK 17, Maven, Node.js 22, Appium 3 with the drivers installed,
// and a running Android emulator (or an iPhone simulator on a Mac agent).
pipeline {
    agent any

    parameters {
        choice(name: 'PLATFORM', choices: ['android', 'ios'], description: 'Which platform to test')
        choice(name: 'SUITE', choices: ['regression.xml', 'smoke.xml'], description: 'TestNG suite to run')
    }

    options {
        timeout(time: 60, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    stages {
        stage('Check tools') {
            steps {
                sh 'java -version && mvn -v && appium --version'
            }
        }
        stage('Get the practice app') {
            steps {
                // Copy the app into framework/apps; change this step if your app comes from elsewhere
                sh 'ls -la framework/apps'
            }
        }
        stage('Start Appium') {
            steps {
                sh 'nohup appium --log framework/appium.log --allow-insecure uiautomator2:chromedriver_autodownload > /dev/null 2>&1 &'
                sh 'sleep 8'
            }
        }
        stage('Run tests') {
            steps {
                dir('framework') {
                    sh "mvn -B test -Dplatform=${params.PLATFORM} -Dsuite=${params.SUITE}"
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'framework/target/surefire-reports/*.xml'
            archiveArtifacts allowEmptyArchive: true, artifacts: 'framework/reports/**, framework/screenshots/**, framework/logs/**, framework/appium.log'
            sh 'pkill -f "appium" || true'
        }
    }
}
