def call(Map config = [:]) {
    pipeline {
        agent { label config.agent ?: 'any' }

        environment {
            APP_NAME = config.appName ?: 'myapp'
        }

        stages {
            stage('Checkout') {
                steps {
                    checkout scm
                }
            }

            stage('Install Dependencies') {
                steps {
                    sh config.installCmd ?: 'npm install'
                }
            }

            stage('Run Tests') {
                steps {
                    sh config.testCmd ?: 'npm test'
                }
            }

            stage('Build') {
                steps {
                    sh config.buildCmd ?: 'npm run build'
                }
            }

            stage('Docker Build & Push') {
                when {
                    branch 'main'
                }
                steps {
                    buildDocker(
                        image: config.dockerImage ?: "myregistry/${APP_NAME}",
                        tag: env.BUILD_NUMBER
                    )
                }
            }
        }

        post {
            always {
                cleanWs()
            }
            failure {
                notifySlack(status: 'FAILED')
            }
            success {
                notifySlack(status: 'SUCCESS')
            }
        }
    }
}
