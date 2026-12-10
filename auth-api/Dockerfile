# Этап 1. Сборка приложения внутри Docker с помощью Maven и Java 21
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -B clean package -DskipTests

# Этап 2. Запуск приложения в отдельном Docker-образе с Java 21
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/auth-api-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]