FROM eclipse-temurin:23-jdk-alpine
VOLUME /tmp
COPY build/libs/*.jar app.jar
ENTRYPOINT ["java","--enable-preview","-jar","/app.jar"]
