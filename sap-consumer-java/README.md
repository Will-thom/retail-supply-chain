# SAP Consumer (Java)

## 📦 Overview

Simulates a SAP integration layer responsible for producing structured business data (orders, inventory, etc.).

## 🧠 Responsibility

* Generate JSON payloads simulating SAP data
* Send data to Producer service via HTTP

## 🔗 Integration

* Sends data to: `producer-java`

## ⚙️ Tech

* Java 17
* Simple HTTP client

## 🚀 Run (via Docker)

Handled by root `docker-compose`

## 📌 Notes

This service represents the **entry point of enterprise data ingestion**, inspired by SAP integrations (RFC, IDoc, OData).
