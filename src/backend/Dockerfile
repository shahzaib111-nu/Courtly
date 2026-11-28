# Courtly backend: build the jar with Maven, then run it on a slim Java 21 image.
# Build:  docker build -t courtly-backend src/backend
# Run:    docker run -p 8081:8081 -v courtly-data:/data --env-file courtly.env courtly-backend

FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src ./src
RUN mvn -q -B -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /build/target/courtly-0.0.1-SNAPSHOT.jar app.jar
# The database (./database), uploads (./uploads) and backups (./backups) are relative paths,
# so running from /data puts all of them on the mounted volume and they survive restarts.
WORKDIR /data
# No VOLUME line: Railway rejects it. Attach a Railway Volume at /data instead
# (with plain Docker, use: docker run -v courtly-data:/data ...).
ENV H2_CONSOLE_ENABLED=false \
    SHOW_SQL=false \
    INCLUDE_STACKTRACE=never \
    JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75"
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
