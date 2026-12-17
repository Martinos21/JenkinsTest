pipeline {
    agent any

    stages {
        stage('Hello') {
            steps {
                echo 'Hello from a Groovy script on GitHub!'
            }
        }

        stage('Groovy test') {
            steps {
                script {
                    def name = 'Jenkins'
                    def numbers = [1, 2, 3, 4, 5]
                    echo "Hi ${name}, the sum of ${numbers} is ${numbers.sum()}"
                    echo "Build #${env.BUILD_NUMBER} on branch ${env.GIT_BRANCH ?: 'unknown'}"
                }
            }
        }

        stage('Shell') {
            steps {
                sh 'echo "Running on: $(hostname)" && date'
            }
        }
    }

    post {
        success { echo 'It works ✅' }
        failure { echo 'Something failed ❌' }
    }
}
