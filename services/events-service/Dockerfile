FROM eclipse-temurin:17

ADD target/events-service-0.0.1-SNAPSHOT.jar events-service.jar


EXPOSE 8090

ENTRYPOINT ["java", "-jar", "events-service.jar"]