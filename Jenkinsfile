pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven-3.9'
    }

    parameters {
        choice(
            name: 'SUITE',
            choices: ['smoke', 'sanity', 'regression'],
            description: 'Select test suite to execute'
        )

        choice(
            name: 'BROWSER',
            choices: ['chrome', 'edge'],
            description: 'Select browser'
        )

        choice(
            name: 'ENV',
            choices: ['qa', 'uat'],
            description: 'Select environment'
        )
    }

    stages {
        stage('Checkout Code') {
            steps {
                checkout scm
            }
        }

        stage('Run Automation Tests') {
            steps {
                script {
                    def tagName = ""

                    if (params.SUITE == "smoke") {
                        tagName = "@smoke"
                    } else if (params.SUITE == "sanity") {
                        tagName = "@sanity"
                    } else if (params.SUITE == "regression") {
                        tagName = "@regression"
                    }

                    bat "mvn clean test -Dcucumber.filter.tags=\"${tagName}\" -Dbrowser=${params.BROWSER} -Denv=${params.ENV}"
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/cucumber-reports/*.xml'

            archiveArtifacts artifacts: 'target/**', allowEmptyArchive: true

            cucumber buildStatus: 'UNSTABLE',
                     fileIncludePattern: 'cucumber.json',
                     jsonReportDirectory: 'target/cucumber-reports'
        }
    }
}