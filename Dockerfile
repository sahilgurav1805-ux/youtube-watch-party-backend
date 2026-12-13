FROM maven:3.9.16-eclipse-temurin-26

WORKDIR /app

COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

RUN chmod +x mvnw

COPY src src

RUN ./mvnw clean package -DskipTests

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "target/watchparty-0.0.1-SNAPSHOT.jar"]
