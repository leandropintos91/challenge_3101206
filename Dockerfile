FROM eclipse-temurin:21.0.9_10-jdk-ubi10-minimal
WORKDIR /app
COPY mvnw ./
COPY mvnw.cmd ./
COPY pom.xml ./
COPY .mvn .mvn
COPY src ./src
RUN ./mvnw clean package -DskipTests
RUN cp target/*.jar app.jar
RUN mkdir -p /app/storage
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]