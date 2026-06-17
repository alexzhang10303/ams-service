FROM openjdk:8-jdk-alpine
ARG JAR_FILE=./target/ams-service-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} /app/ams-service-0.0.1-SNAPSHOT.jar
EXPOSE 9006
ENTRYPOINT ["java","-Dfile.encoding=UTF-8","-Dsun.jnu.encoding=UTF-8","-jar","/app/ams-service-0.0.1-SNAPSHOT.jar"]