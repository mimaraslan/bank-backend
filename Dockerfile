# Build stage
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./
COPY src src

RUN chmod +x gradlew && ./gradlew bootJar -x test --no-daemon

# Run stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

RUN addgroup -S spring && adduser -S spring -G spring \
    && apk add --no-cache wget

USER spring:spring

COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080

# Docker Compose ağında postgres servisine bağlan, port 8080
ENV SERVER_PORT=8080 \
    SPRING_PROFILES_ACTIVE=docker \
    SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/bankdb \
    SPRING_DATASOURCE_USERNAME=postgres \
    SPRING_DATASOURCE_PASSWORD=123456789 \
    SPRING_JPA_HIBERNATE_DDL_AUTO=update

HEALTHCHECK --interval=30s --timeout=5s --start-period=60s --retries=3 \
  CMD wget -qO- http://localhost:8080/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "app.jar"]
