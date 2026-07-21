# Stage 1: Build the application using Maven
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copy Maven POM and pre-fetch dependencies (for caching efficiency)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source files and build executable JAR
COPY src ./src
RUN mvn package -DskipTests

# Stage 2: Lightweight Runtime Container
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copy built artifact from build stage
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]