#!/bin/bash

export JAVA_HOME=/c/Program\ Files/Java/jdk-1.8
sed -i 's/^cl.fonasa.deploy.version=.*/cl.fonasa.deploy.version='$(date +'%m%d.%H%M')'/' src/main/resources/application.properties
cat src/main/resources/application.properties

java -version
sh mvnw --version

# Echo de variables de entorno
echo JAVA_HOME=$JAVA_HOME
echo "##################################################"
echo "##################################################"
# Iniciar la aplicación profile SQA
sh mvnw clean package
