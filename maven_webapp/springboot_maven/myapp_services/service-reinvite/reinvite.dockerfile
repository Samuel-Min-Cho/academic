FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/service-reinvite-0.0.1-SNAPSHOT.war app.war
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "app.war"]
