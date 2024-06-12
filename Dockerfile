FROM openjdk:18.0-slim

ENV TZ=America/Santiago
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

COPY target/*.jar app.jar



ENTRYPOINT ["java","-jar","/app.jar"]





# docker build -t api-multiprestador . --progress plain
# docker run -p 8080:8080 api-multiprestador