pipeline {
    agent any
    environment {
        // Define environment variables - jenkins set script
        ECS_CLUSTER = 'api-multiprestador'
        SERVICE_NAME = 'api-multiprestador'
        TASK_FAMILY = 'api-multiprestador'
        JSON_DEFINCION_TAREA = 'cicd/PRODUCCION-api-multiprestador.json'
        AWS_DEFAULT_PROFILE = 'ambiente_produccion'
        APP = 'api-multiprestador'
        IMAGE_TAG = 'latest' 
        FECHA_HORA = sh(script: 'date +%Y%m%d%H%M%S', returnStdout: true).trim()
        REPOSITORIO_ECR = '992382804587.dkr.ecr.us-east-1.amazonaws.com/api-multiprestador:latest'
        TASK_REVISION = '' // Aquí inicializamos la variable
        DOCKER_LOGIN = '' // Aquí inicializamos la variable
        SONARQUBE_URL = 'http://10.90.41.28:9000/' // URL de SonarQube
        PROJECT_KEY = 'api-multiprestador' // Clave del proyecto
    }

    stages {

         stage('SonarQube Analysis') {
            steps {
                withCredentials([string(credentialsId: 'SonarQube', variable: 'SONARQUBE_TOKEN')]) {
                    script {
                        withSonarQubeEnv('SonarQube') { // Configuración de SonarQube en Jenkins
                            def scannerHome = tool 'sonar-scanner' // Nombre de la instalación configurada en Jenkins
                            sh """
                            ${scannerHome}/bin/sonar-scanner \
                                -Dsonar.projectKey=${PROJECT_KEY} \
                                -Dsonar.sources=. \
                                -Dsonar.host.url=${SONARQUBE_URL} \
                                -Dsonar.lang.patterns.c++=**/*.cxx,**/*.cpp,**/*.cc,**/*.c,**/*.hxx,**/*.hpp,**/*.hh,**/*.h \
                                -Dsonar.lang.patterns.docker=**/Dockerfile \
                                -Dsonar.lang.patterns.dockerfile= \
                                -Dsonar.token=$SONARQUBE_TOKEN
                            """
                        }
                    }
                }
            }
        }
        stage('Login to ECR') {
            steps {
                script {
                    DOCKER_LOGIN = sh(script: "aws ecr get-login-password --region us-east-1  | docker login --username AWS --password-stdin $REPOSITORIO_ECR", returnStatus: true)
                    if (DOCKER_LOGIN != 0) {
                        error 'Error al hacer login en ECR'
                    }
                   
                }
            }
        }
        stage('Build and Push Docker Image') {
            steps {
                script {
                    echo "Construyendo la imagen Docker"
                    echo "DOCKER_LOGIN: $DOCKER_LOGIN"
                    sh "docker build -t $APP ."
                    sh "docker tag $APP:$IMAGE_TAG $REPOSITORIO_ECR"
                    sh "docker push $REPOSITORIO_ECR"
                }
            }
        }

        stage('Update ECS Task Definition') {
            steps {
                 script {
                    sh "aws ecs register-task-definition  --family $TASK_FAMILY --cli-input-json file://$JSON_DEFINCION_TAREA"
                    TASK_REVISION = sh(script: "aws ecs describe-task-definition  --task-definition $TASK_FAMILY | egrep 'revision' | tr '/' ' ' | awk '{print \$2}' | sed 's/,\$//' ", returnStdout: true).trim()
                    echo "TAREA: $TASK_FAMILY"
                    echo "REVISION: $TASK_REVISION"
                    echo "SERVICIO: $SERVICE_NAME"
                    echo "CLUSTER: $ECS_CLUSTER"
                }
            }
        }

        stage('Update ECS Service') {
            steps {
                 script {
                    sh "aws ecs update-service  --cluster $ECS_CLUSTER --service $SERVICE_NAME --task-definition ${TASK_FAMILY}:${TASK_REVISION} --desired-count 2 "
                }
            }
        }
    }

    post {
        always {
            script {
                // Limpiar el build de Docker
                sh 'docker system prune -f'
            }
        }
    }
}