
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Redis Demo repository is ready'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker compose -p redis-demo build'
            }
        }

        stage('Deploy') {
            steps {
                bat 'docker compose -p redis-demo up -d'
            }
        }
    }
}
