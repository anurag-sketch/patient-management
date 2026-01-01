FROM eclipse-temurin:25-jdk
WORKDIR /app
COPY target/notification-service-0.0.1-SNAPSHOT.jar ./app.jar
EXPOSE 4006
ENTRYPOINT ["java","-jar","app.jar"]
