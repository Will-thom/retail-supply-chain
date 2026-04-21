FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY src ./src
RUN javac -cp ".:mongo-java-driver-4.11.0.jar" src/main/java/com/retail/supplychain/consolidator/Application.java
CMD ["java", "-cp", "src/main/java", "com.retail.supplychain.consolidator.Application"]