FROM openjdk:21-jdk-slim

# Usa la variable ARG que ya definiste
ARG JAR_FILE=target/*.jar

# Copia el archivo usando el nombre correcto o usa la variable
COPY ${JAR_FILE} app.jar

EXPOSE 8080

# Corrige la ruta del JAR en el ENTRYPOINT
ENTRYPOINT ["java", "-jar", "app.jar"]