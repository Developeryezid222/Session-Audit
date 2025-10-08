FROM openjdk:17

WORKDIR /app

COPY target/login-course-0.0.1-SNAPSHOT.jar app.jar


EXPOSE 9191

ENTRYPOINT ["java", "-jar", "app.jar"]