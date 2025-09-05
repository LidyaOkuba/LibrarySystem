FROM openjdk:21
EXPOSE 8080
ADD target/library-system.jar library-system.jar
ENTRYPOINT ["java", "-jar", "/library-system.jar"]