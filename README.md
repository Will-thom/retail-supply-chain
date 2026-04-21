# Retail Supply Chain — Polyglot Microservices (Docker-First)

## 📦 Overview

This project is a **polyglot microservices architecture** designed to simulate a **retail supply chain ecosystem**, inspired by real-world enterprise scenarios such as SAP integrations, logistics, inventory, and order processing.

The system demonstrates:

* Docker-first development approach
* Monorepo organization
* Polyglot services (Java, C++, Python, Go, Rust, .NET, Node.js)
* Service-to-service communication
* Data consolidation into MongoDB

---

## 🧠 Business Context

This MVP simulates a **retail company backend**, where multiple systems interact to process:

* Orders
* Inventory
* Logistics data
* Financial information

A central goal is to **consume structured data (simulating SAP)** and distribute it across multiple processing services, consolidating results into a unified data store.

---

## 🏗️ Architecture

```
SAP Consumer (Java)
        │
        ▼
Producer (Java)
        │
        ├──► Polyglot Workers
        │       ├── C++
        │       ├── Python
        │       ├── Go
        │       ├── Rust
        │       ├── .NET
        │       └── Node.js
        │
        ▼
Consolidator (Java)
        │
        ▼
MongoDB
```

---

## ⚙️ Tech Stack

| Layer              | Technology                           |
| ------------------ | ------------------------------------ |
| Core Services      | Java (JDK 17)                        |
| Workers            | C++, Python, Go, Rust, .NET, Node.js |
| Database           | MongoDB                              |
| Containerization   | Docker & Docker Compose              |
| Architecture Style | Microservices / Event Simulation     |

---

## 🚀 Running the Project

### Prerequisites

* Docker
* Docker Compose

### Run everything

```bash
docker-compose up --build
```

---

## 🔍 What to Expect

Once running, you should see logs like:

* `SAP Consumer started`
* `Producer started`
* `Consolidator started`
* Workers starting in different languages

And periodic messages such as:

* JSON being generated
* Data being forwarded between services
* Data being stored in MongoDB

---

## 🧪 Current Status

✅ Docker environment validated
✅ Services build and run
✅ Inter-service communication (basic)
✅ MongoDB integration

---

## 📁 Project Structure

```
retail-supply-chain/
├── sap-consumer-java/
├── producer-java/
├── consolidator-java/
├── cplusplus-worker/
├── python-worker/
├── go-worker/
├── rust-worker/
├── dotnet-worker/
├── nodejs-worker/
└── docker-compose.yml
```

---

## 🎯 Goals of this Project

* Demonstrate real-world backend architecture skills
* Showcase polyglot integration capabilities
* Simulate enterprise-grade system design (SAP-like integration)
* Provide a portfolio-ready project for LinkedIn

---

## 🚧 Next Steps (Planned)

* Introduce message broker (Kafka or RabbitMQ)
* Add real data transformation logic
* Improve observability (logs, metrics)
* Add API layer for querying data
* Build a web dashboard for data visualization

---

## 👨‍💻 Author

Francisco Silva, Backend Engineer with 20+ years of experience in Java and distributed systems, exploring modern architectures, polyglot environments, and enterprise integration patterns.

---
