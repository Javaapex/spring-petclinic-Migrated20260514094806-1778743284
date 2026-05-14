FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /build
COPY pom.xml .
COPY src ./src

# Build with proper error handling
RUN mvn clean package -DskipTests -q -o 2>/dev/null || mvn clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copy the built JAR from builder
COPY --from=builder /build/target/system-service-1.0.0.jar /app/app.jar

# Create a non-root user for security
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

EXPOSE 8400

HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD java -cp /app/app.jar -Dspring.boot.application.class=com.microservices.Application \
    -Dspring.profiles.active=production \
    -Dspring.shell.command.help.enabled=false \
    org.springframework.boot.actuate.health.HealthEndpoint || exit 1

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
