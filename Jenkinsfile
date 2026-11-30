pipeline {
    agent any
    environment {
        DOCKERHUB = credentials('dockerhub-creds')
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build images') {
            steps { sh 'docker compose build' }
        }
        stage('Push images') {
            steps {
                sh 'echo "$DOCKERHUB_PSW" | docker login -u "$DOCKERHUB_USR" --password-stdin'
                sh 'docker compose push backend frontend'
            }
        }
        stage('Deploy') {
            steps { sh 'docker compose up -d' }
        }
    }
    post {
        always { sh 'docker logout || true' }
    }
}
