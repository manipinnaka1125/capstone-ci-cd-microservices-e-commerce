# Use Maven image to build and run (no need for separate JDK image)
FROM maven:3.9.6-eclipse-temurin-17

WORKDIR /app

# Copy pom.xml and source code
COPY pom.xml .
COPY src ./src

# Build the JAR
RUN mvn clean package -DskipTests

# Expose Spring Boot port
EXPOSE 8083
# Run the JAR
CMD ["java", "-jar", "target/customer-service-0.0.1-SNAPSHOT.jar"]
