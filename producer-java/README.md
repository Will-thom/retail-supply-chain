# Producer (Java)

## 📦 Overview

Receives data from SAP Consumer and distributes it downstream.

## 🧠 Responsibility

* Accept HTTP POST requests
* Forward data to downstream services (currently Consolidator)

## 🔗 Integration

* Receives from: `sap-consumer-java`
* Sends to: `consolidator-java`

## ⚙️ Tech

* Java 17
* Embedded HTTP server

## 🚀 Run

Handled by root `docker-compose`

## 📌 Notes

Acts as a **data distribution layer**, similar to an API Gateway or event producer.
