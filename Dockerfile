FROM openjdk:21
EXPOSE 8080
ADD target/*.jar ann-traders.jar
ENTRYPOINT ["java", "-jar", "ann-traders.jar"]