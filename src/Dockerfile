# Use Java runtime
FROM openjdk:17

# Set working directory
WORKDIR /app

# Copy JAR file into container
COPY out/artifacts/Main.jar app.jar

# Run the application
ENTRYPOINT ["java", "-jar", "Main.jar"]