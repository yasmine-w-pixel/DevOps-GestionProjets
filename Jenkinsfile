pipeline {
    agent any

    tools {
        jdk 'jdk21'
        maven 'maven'
    }

    environment {
        IMAGE = 'yasouu/studentmang-app'
    }

    stages {
        stage('1 - Récupération du code') {
            steps {
                git branch: 'backend',
                    credentialsId: 'github-creds',
                    url: 'https://github.com/yasmine-w-pixel/DevOps-GestionProjets.git'
            }
        }

        stage('2 - Création du livrable') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('3 - Création de l\'image Docker') {
            steps {
                sh 'docker build -t $IMAGE:latest .'
            }
        }

        stage('4 - Push sur Docker Hub') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                                  usernameVariable: 'DOCKER_USER',
                                                  passwordVariable: 'DOCKER_PASS')]) {
                    sh 'printenv DOCKER_PASS | docker login -u "$DOCKER_USER" --password-stdin'
                    retry(3) {
                        sh 'docker push $IMAGE:latest'
                    }
                }
            }
        }
    }
}
