pipeline {
    agent any
    parameters {
        string(name: 'STATEMENT', defaultValue: 'hello; ls /', description: 'What should I say?')
        string(name: 'Greeting', defaultValue: 'Hello', description: 'How should I greet the world?')
    }
    stages {
        stage('Hello') {
            steps {
                sh '''
                    echo "------------ build start -------------"
                    ls -la
                    git clone https://github.com/DimaRT-ED/gitTaasuka1.git
                    cd gitTaasuka1
                    chmod +x run.sh
                    ./run.sh
                    echo "------------ build finish -------------"
                '''
            }
        }
        stage('Goodbye') {
            steps {
                sh '''
                    echo "------------ test start -------------"
                    echo "-------  Start of Stage Test  -------"
		            echo "${params.Greeting} World!"
                    echo "------------ test finish -------------"
                '''
            }
        }
        stage('post') {
            steps {
                sh '''
                    echo "------------ deploy start -------------"
                    echo "JOB_NAME : $JOB_NAME"
                    echo "BUILD_NUMBER : $BUILD_NUMBER"
                    pwd
                    echo "WORKSPACE folder : $WORKSPACE"
                    ls -la
                    echo "------------ deploy finish -------------"
                '''
            }
        }
    }
    post {
        success {
            echo 'Pipeline completed successfully.'
        }
        failure {
            echo 'Pipeline failed.'
        }
        always {
            echo 'Post Always part.'
        }
    }
}
