
pipeline {
    agent any

    tools {
        maven 'maven'
        jdk 'jdk21'
    }

    environment {
        IMAGE_NAME     = 'shopping-cart'
        IMAGE_TAG      = "${env.BUILD_NUMBER}"
        CONTAINER_NAME = 'shopping-cart'
        APP_PORT       = '8070'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Check Java') {
            steps {
                sh '''
                    echo "Checking Java version"
                    java -version
                    javac -version
                    mvn -version
                '''
            }
        }

        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        // NEW: SonarQube Analysis

         stage('SonarQube Analysis') {
             steps {
                 withSonarQubeEnv('SonarQube-New') {
                    withCredentials([
                 string(
                    credentialsId: 'sonarqube-token',
                    variable: 'SONAR_TOKEN'
                )
                ]) {
                sh '''
                    mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:5.5.0.6356:sonar \
                    -Dsonar.projectKey=shopping-cart \
                    -Dsonar.projectName="Shopping Cart" \
                    -Dsonar.host.url=$SONAR_HOST_URL \
                    -Dsonar.token=$SONAR_TOKEN
                '''
                    }
                }
            }
        }
        
        stage('Package') {
            steps {
                sh 'mvn -B package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh "docker build -f docker/Dockerfile -t ${IMAGE_NAME}:${IMAGE_TAG} -t ${IMAGE_NAME}:latest ."
            }
        }
        stage('Docker Hub Push') {
            steps {
                withCredentials([usernamePassword(
                   credentialsId: 'dockerhub-credentials',
                   usernameVariable: 'DOCKER_USER',
                   passwordVariable: 'DOCKER_PASS'
                   )]) {
                sh '''
                   set +x

                      echo "$DOCKER_PASS" | docker login \
                      -u "$DOCKER_USER" --password-stdin

                    docker tag shopping-cart:latest \
                      gayu369/shopping-cart:latest

                    docker tag shopping-cart:${BUILD_NUMBER} \
                      gayu369/shopping-cart:${BUILD_NUMBER}

                    docker push gayu369/shopping-cart:latest

                    docker push gayu369/shopping-cart:${BUILD_NUMBER}

                    docker logout
                 '''
                 }
             }
        }
        stage('Deploy') {
            steps {
                sh """
                    docker rm -f ${CONTAINER_NAME} || true
                    docker run -d --name ${CONTAINER_NAME} -p ${APP_PORT}:${APP_PORT} ${IMAGE_NAME}:latest
                """
            }
        }
    }

    post {
        success {
            echo "Shopping Cart deployed: http://<server-ip>:${APP_PORT}"
        }
        failure {
            echo 'Pipeline failed. Check the stage logs.'
        }
    }
}
