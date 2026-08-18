pipeline {
    agent any
    stages {
        stage('Hello') {
            steps {
                sh '''
                    ls -la
                    git clone https://github.com/DimaRT-ED/gitTaasuka1.git
                    echo "------------ build start -------------"
                    cat <<EOF >  index.html
                    <html lang="en">
                    <head>
                        <title>Sample HTML Page</title>
                    </head>
                    <body>
                        <h1> Hello , World ! </h1>
                        <p>This is a sample Hello HTML page.</p>
                    </body>
                    </html>
                    EOF
                    sleep 5
                    echo "------------ build finish -------------"
                    ls -la
                '''
            }
        }
        stage('Goodbye') {
            steps {
                sh '''
                    echo "------------ test start -------------"
                    result=`grep "Hello" index.html | wc -l`
                    echo "result = $result"
                    if [ "$result" = "2" ]
                    then 
                      echo "Test Passed"
                      exit 0
                    else
                      echo "Test Failed"
                      exit 1
                    fi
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
