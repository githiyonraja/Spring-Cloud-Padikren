FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY target/insurance-agent-registration-0.0.1-SNAPSHOT.jar insurance-agent-registration.jar

EXPOSE 8085

ENTRYPOINT ["java", "-jar", "insurance-agent-registration.jar"]
