pipeline {
    agent any

    tools {
        jdk 'JDK-21'
        maven 'Maven-3'
    }

    environment {
    DOCKERHUB_REPO = 'aws-devops-cicd-demo'
    K8S_HOST = '172.31.37.205'
    K8S_USER = 'ec2-user'
    K8S_SSH_KEY = '/var/lib/jenkins/.ssh/k8s_deploy_key'
}

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code checked out from GitHub'
            }
        }

        stage('Build & Test') {
            steps {
                sh 'mvn clean test package'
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

        stage('Docker Build & Push') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKERHUB_USERNAME',
                        passwordVariable: 'DOCKERHUB_PASSWORD'
                    )
                ]) {
                    sh '''
                        set +x
                        IMAGE="$DOCKERHUB_USERNAME/$DOCKERHUB_REPO:$BUILD_NUMBER"

                        docker build -t "$IMAGE" .

                        echo "$DOCKERHUB_PASSWORD" | docker login \
                            --username "$DOCKERHUB_USERNAME" \
                            --password-stdin

                        docker push "$IMAGE"
                        docker logout
                    '''
                }
            }
        }

                stage('Deploy to Kubernetes') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKERHUB_USERNAME',
                        passwordVariable: 'DOCKERHUB_PASSWORD'
                    )
                ]) {
                    sh '''
                        ansible-playbook \
                        -i "${K8S_HOST}," \
                        ansible/deploy-app.yml \
                        -u "${K8S_USER}" \
                        --private-key "${K8S_SSH_KEY}" \
                        -e "image=$DOCKERHUB_USERNAME/$DOCKERHUB_REPO:$BUILD_NUMBER"
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'CI/CD PIPELINE SUCCESS!'
        }
        failure {
            echo 'CI/CD PIPELINE FAILED!'
        }
    }
}
