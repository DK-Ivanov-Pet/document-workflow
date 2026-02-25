FROM maven:4.0.0-rc-5-sapmachine-25 AS build
WORKDIR /app

COPY ./pom.xml ./pom.xml
COPY ./document-generator-service ./document-generator-service
COPY ./document-workflow-service ./document-workflow-service

RUN mvn clean package -pl document-workflow-service -am -DskipTests -f /app/pom.xml

FROM cimg/openjdk:25.0.1
WORKDIR /app
COPY --from=build /app/document-workflow-service/target/document-workflow-service.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
