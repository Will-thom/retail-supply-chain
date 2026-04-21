FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY src ./src
RUN javac src/main/java/com/retail/supplychain/producer/Application.java
CMD ["java", "-cp", "src/main/java", "com.retail.supplychain.producer.Application"]
