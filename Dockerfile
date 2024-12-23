# Etapa 1: Construir la aplicación con Maven
FROM maven:3.8.7-openjdk-18-slim AS build

# Establecer el directorio de trabajo
WORKDIR /app

# Copiar el archivo pom.xml y descargar dependencias
COPY pom.xml ./
RUN mvn dependency:go-offline

# Copiar el código fuente y construir el proyecto
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: Ejecutar la aplicación en OpenJDK
FROM openjdk:18.0-slim

# Establecer la zona horaria
ENV TZ=America/Santiago
ENV SPRING_PROFILES_ACTIVE=PRDAWS
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# Copiar el archivo .jar desde la fase de compilación
COPY --from=build /app/target/*.jar app.jar

# Ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "/app.jar"]
