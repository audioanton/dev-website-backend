 # syntax=docker/dockerfile:1
FROM eclipse-temurin:24-jdk-alpine AS base
WORKDIR /app
COPY --chmod=0755 mvnw mvnw
COPY .mvn/ .mvn/
COPY ./src src/

FROM base AS test
WORKDIR /app
RUN --mount=type=secret,id=BREVO_API_KEY \
    --mount=type=bind,source=pom.xml,target=pom.xml \
    --mount=type=cache,target=/root/.m2 \
    BREVO_API_KEY=$(cat /run/secrets/BREVO_API_KEY) \
    ./mvnw test

FROM base AS install
WORKDIR /app
RUN apk --no-cache add bash curl
RUN --mount=type=bind,source=pom.xml,target=pom.xml \
    --mount=type=cache,target=/root/.m2 \
    ./mvnw clean package -DskipTests
ENTRYPOINT ["java","-jar","/app/target/backend.jar"]

# export BREVO_API_KEY=<api-key>
# docker build --secret "id=BREVO_API_KEY" -t dev-backend-test --progress=plain --no-cache --target=test .