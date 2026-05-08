# Use JDK 17
FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy the jar built by Maven
COPY target/service-frontend-0.0.1-SNAPSHOT.war app.war

# Expose the port
EXPOSE 8081

# Run the jar
ENTRYPOINT ["java", "-jar", "app.war"]
