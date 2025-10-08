FROM openjdk:17

WORKDIR /app

COPY target/rate-limit-service-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 9191

ENTRYPOINT ["java", "-jar", "app.jar"]