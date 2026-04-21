# Consolidator (Java)

## 📦 Overview

Central service responsible for aggregating and persisting data.

## 🧠 Responsibility

* Receive processed data
* Persist into MongoDB

## 🔗 Integration

* Receives from: `producer-java`
* Writes to: `MongoDB`

## ⚙️ Tech

* Java 17
* MongoDB driver

## 🚀 Run

Handled by root `docker-compose`

## 📌 Notes

Represents a **data aggregation and persistence layer**, common in analytics and reporting systems.
