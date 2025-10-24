FROM openjdk:21-oracle
COPY build/libs/Main-0.0.1-SNAPSHOT.jar backend.jar
ENTRYPOINT ["java", "-jar", "/backend.jar"]
EXPOSE 8020

