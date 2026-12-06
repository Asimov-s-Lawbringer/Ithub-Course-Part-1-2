FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN javac -d . Main.java
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=build /app/Docker ./Docker
ENTRYPOINT ["java", "Docker.Main"]

