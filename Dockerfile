# syntax=docker/dockerfile:1
FROM eclipse-temurin:17-jdk-alpine AS builder
WORKDIR /app

# 1. Copy Gradle wrapper first (rarely changes)
COPY gradlew .
COPY gradle gradle
RUN chmod +x gradlew

# 2. Copy build scripts & source
COPY build.gradle.kts settings.gradle.kts ./
COPY src src

# 3. Persist Gradle caches across Docker builds using BuildKit
RUN --mount=type=cache,target=/root/.gradle/caches \
    --mount=type=cache,target=/root/.gradle/wrapper \
    ./gradlew bootJar --no-daemon --parallel --build-cache -x test && \
    rm -f build/libs/*-plain.jar

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

COPY --from=builder /app/build/libs/*.jar app.jar

EXPOSE 4000
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]