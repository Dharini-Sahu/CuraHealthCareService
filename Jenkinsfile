pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    triggers {
        pollSCM('H/5 * * * *')   // check GitHub for new commits
        cron('H 2 * * *')        // nightly run
    }

    options {
        timestamps()
        disableConcurrentBuilds()
        timeout(time: 20, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {
        stage('Build') {
            steps {
                dir('CuraHealthCareService') {
                    bat 'if exist Reports rmdir /s /q Reports'
                    bat 'mvn -B clean test-compile'
                }
            }
        }
        stage('Test') {
            steps {
                dir('CuraHealthCareService') {
                    bat 'mvn -B test -Dheadless=true'
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'CuraHealthCareService/target/surefire-reports/TEST-*.xml'
            archiveArtifacts allowEmptyArchive: true, artifacts: 'CuraHealthCareService/Reports/*.html, CuraHealthCareService/logs/*.log'
        }
    }
}
