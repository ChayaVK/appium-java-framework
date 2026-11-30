// Jenkins pipeline for the QAMadeEasy Appium framework.
// The Jenkins agent must have: JDK 17 or newer, Maven, Node.js 22, Appium 3 with the drivers installed,
// and a running Android emulator (or an iPhone simulator on a Mac agent).
pipeline {
    agent any

    parameters {
        choice(name: 'PLATFORM', choices: ['android', 'ios'], description: 'Which platform to test')
        choice(name: 'SUITE', choices: ['regression.xml', 'smoke.xml'], description: 'TestNG suite to run')
        string(name: 'APP_SOURCE', defaultValue: '/opt/qamadeeasy/apps',
               description: 'Folder on the agent that holds QAMadeEasyShop.apk and/or QAMadeEasyShop.app')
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
                // The app files are not in Git, so copy them from a folder on the agent into framework/apps
                sh "cp -R '${params.APP_SOURCE}'/QAMadeEasyShop.* framework/apps/ && ls -la framework/apps"
            }
        }
        stage('Run tests') {
            steps {
                dir('framework') {
                    // Appium is started in the same step as the tests: Jenkins stops background
                    // processes when the step that started them ends.
                    sh """
                        appium --log appium.log --allow-insecure uiautomator2:chromedriver_autodownload > /dev/null 2>&1 &
                        sleep 8
                        mvn -B test -Dplatform=${params.PLATFORM} -Dsuite=${params.SUITE}
                    """
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'framework/target/surefire-reports/*.xml'
            archiveArtifacts allowEmptyArchive: true,
                artifacts: 'framework/reports/**, framework/screenshots/**, framework/logs/**, framework/appium.log'
            sh 'pkill -f "appium" || true'
        }
    }
}
