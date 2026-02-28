pipeline {
    agent any

    stages {

        stage('Clone') {
            steps {
                git 'https://github.com/Kousarbegumqadri/edas-platform.git'
            }
        }

        stage('Build Maven') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t edas-platform .'
            }
        }

        stage('Run Container') {
            steps {
                bat 'docker rm -f edas-container || exit 0'
                bat 'docker run -d -p 9090:8080 --name edas-container edas-platform'
            }
        }
    }
}