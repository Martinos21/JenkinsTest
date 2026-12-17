@Library('my-lib') _

pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                hello('Martin')
            }
        }
    }
}
