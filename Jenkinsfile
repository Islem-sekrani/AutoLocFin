pipeline {
    agent any

    options {
        skipDefaultCheckout()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'chmod +x mvnw'
                sh './mvnw -B clean package -DskipTests'
            }
        }

        stage('Tests') {
            steps {
                sh './mvnw -B test'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t "autolocfin:jenkins-$BUILD_NUMBER" .'
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
                stage('Docker Push') {
                    steps {
                        withCredentials([usernamePassword(
                            credentialsId: 'dockerhub-atelier4',
                            usernameVariable: 'DOCKERHUB_USER',
                            passwordVariable: 'DOCKERHUB_TOKEN'
                        )]) {
                            sh '''
                                set +x
                                DOCKER_CONFIG="$(mktemp -d)"
                                export DOCKER_CONFIG
                                trap 'rm -f "$DOCKER_CONFIG/config.json"; rmdir "$DOCKER_CONFIG" || true' EXIT

                                printf '%s' "$DOCKERHUB_TOKEN" |
                                    docker login --username "$DOCKERHUB_USER" --password-stdin

                                remote_image="islemsekrani/atelier4-app:autolocfin-jenkins-$BUILD_NUMBER"
                                docker tag "autolocfin:jenkins-$BUILD_NUMBER" "$remote_image"
                                docker push "$remote_image"
                            '''
                        }
                    }
                }
    }
}