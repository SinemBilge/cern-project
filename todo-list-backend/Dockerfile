FROM openjdk:11-jdk-slim as builder

WORKDIR /app

COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .
COPY gradle.properties .
COPY todo-list-backend/build.gradle ./todo-list-backend/
COPY todo-list-backend/src ./todo-list-backend/src

RUN chmod +x ./gradlew
RUN ./gradlew :todo-list-backend:bootJar --no-daemon --stacktrace

FROM openjdk:11-jre-slim

WORKDIR /app

COPY --from=builder /app/todo-list-backend/build/libs/todo-list-backend.jar app.jar

EXPOSE 8099

CMD ["java", "-jar", "app.jar"]
