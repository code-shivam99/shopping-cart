# Run from the project root:  docker build -f docker/Dockerfile -t shopping-cart:latest .
# Requires the jar to be built first (mvn clean package)
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app
COPY target/shopping-cart.jar app.jar

EXPOSE 8070
ENTRYPOINT ["java", "-jar", "app.jar"]
