# operando usando GitBash
# Windows java instalado en C:\Program Files\Java\jdk-1.8
export JAVA_HOME=/c/Program\ Files/Java/jdk-1.8
export PATH=$JAVA_HOME/bin:$PATH

java -version
sh mvnw --version

# Echo de variables de entorno
echo JAVA_HOME=$JAVA_HOME
echo "##################################################"
echo "##################################################"
# Iniciar la aplicación profile SQA
sh mvnw clean
sh mvnw spring-boot:run