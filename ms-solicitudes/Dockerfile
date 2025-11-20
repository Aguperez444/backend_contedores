# Build stage
FROM maven:3.9-eclipse-temurin-23 AS builder
WORKDIR /workspace

# Copy whole multi-module project to build only the ms-solicitudes module
COPY . .

# Build only the ms-solicitudes module (and its dependencies) skipping tests
RUN mvn -q -DskipTests -pl ms-solicitudes -am package

# Runtime stage
FROM eclipse-temurin:23-jre
WORKDIR /app

# Copy fat jar from the builder
COPY --from=builder /workspace/ms-solicitudes/target/*.jar /app/app.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","/app/app.jar"]
