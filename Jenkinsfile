pipeline {
    agent any

    tools {
        jdk 'JDK-21'
        maven 'Maven-3'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code from GitHub'
            }
        }

        stage('Check Java') {
            steps {
                sh 'java -version'
                sh 'mvn -version'
            }
        }

        stage('Build & Test') {
            steps {
                sh 'mvn clean test'
            }
        }

        stage('SonarQube Analysis') {
    steps {
        withSonarQubeEnv('SonarQube-Server') {
            sh '''
                mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.1.0.4751:sonar \
                -Dsonar.projectKey=aws-devops-cicd-demo \
                -Dsonar.projectName=AWS-DevOps-CI-CD
            '''
        }
    }
}
    stage('Quality Gate') {
    steps {
        timeout(time: 5, unit: 'MINUTES') {
            waitForQualityGate abortPipeline: true
        }
    }
}
    }

    post {
        success {
            echo 'BUILD SUCCESS!'
        }
        failure {
            echo 'BUILD FAILED!'
        }
    }
}
