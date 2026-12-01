pipeline {
    agent any
    stages {
        stage('installation check') {
            steps {
                sh 'terraform version'
            }
        }
        stage('initialization') {
            steps {
                sh 'terraform init'
            }
        }
        stage('validate') {
            steps {
                sh 'terraform validate'
            }
        }
        stage('destroying') {
            steps {
                input message: 'Destroy AWS RDS resources in this state?', ok: 'Destroy'
                sh 'terraform destroy --auto-approve'
            }
        }
    }
    post {
        always {
            emailext body: '''Hi,

     The jenkins has been failed . please check it.

     Thanks
     Devops Team''', subject: 'testing jenkins pipeline: $JOB_URL', to: 'malleshdevops2021@outlook.com'
        }
        cleanup {
            cleanWs()
        }
    }
}
