 # syntax=docker/dockerfile:1
FROM eclipse-temurin:24-jdk-alpine AS base
WORKDIR /app
COPY --chmod=0755 mvnw mvnw
COPY .mvn/ .mvn/

FROM base AS package
RUN apk --no-cache add bash curl
COPY ./src src/

FROM package AS test
WORKDIR /app
RUN --mount=type=secret,id=BREVO_API_KEY \
    --mount=type=secret,id=EMAIL_SENDER \
    --mount=type=bind,source=pom.xml,target=pom.xml \
    --mount=type=cache,target=/root/.m2 \
    BREVO_API_KEY=$(cat /run/secrets/BREVO_API_KEY) \
    EMAIL_SENDER=$(cat /run/secrets/EMAIL_SENDER) \
    ./mvnw test

FROM package AS build
WORKDIR /app
RUN --mount=type=bind,source=pom.xml,target=pom.xml \
    --mount=type=cache,target=/root/.m2 \
    ./mvnw clean package -DskipTests
ENTRYPOINT ["java","-jar","/app/target/backend.jar"]

