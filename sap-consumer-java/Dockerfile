FROM eclipse-temurin:8-jdk-alpine
WORKDIR /app
COPY src ./src
RUN javac src/main/java/com/retail/supplychain/sap_consumer/Application.java
CMD ["java", "-cp", "src/main/java", "com.retail.supplychain.sap_consumer.Application"]