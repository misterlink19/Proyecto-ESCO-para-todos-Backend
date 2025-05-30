FROM openjdk:21-jdk-slim

ARG JAR_FILE=target/*.jar

# Copia el .jar
COPY ${JAR_FILE} app.jar

# Copia el archivo .env para dotenv
COPY .env .env

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
