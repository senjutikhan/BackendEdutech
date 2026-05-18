FROM openjdk:17-jdk-alpine
ARG JAR_FILE=target/*.jar
COPY ./target/EdutechApp-0.0.1-SNAPSHOT.jar /home/app.jar
ENTRYPOINT [ "java","-jar","/home/app.jar" ]
EXPOSE 8000
