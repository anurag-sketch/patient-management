# PulseCare - Distributed HealthCare Microservices System

A **production-style, event-driven microservices architecture** built using **Spring Boot**, **Kafka**, **gRPC**, **Docker**, **Prometheus**, and **Grafana**.  
This project simulates a real-world healthcare backend with **secure authentication**, **asynchronous communication**, and **end-to-end observability**.

---

## Overview

This system manages patient data while integrating billing, notifications, analytics, and authentication using loosely coupled microservices.

Key goals:
- Secure API access using JWT
- Event-driven communication using Kafka
- Inter-service communication using gRPC
- Centralized routing via API Gateway
- Real-time monitoring with Prometheus & Grafana
- Fully containerized using Docker

---

## Architecture

<img width="891" height="561" alt="Untitled Diagram drawio" src="https://github.com/user-attachments/assets/a4c4a9dc-1290-4658-b3c0-b618e15c1829" />


## Microservices

### 1️⃣ API Gateway
**Single entry point** for all client requests.

**Responsibilities**
- Routes requests to internal services
- Prevents direct exposure of service ports
- Validates JWT tokens for secured endpoints

**Tech**
- Spring Cloud Gateway
- Spring Boot

---

### 2️⃣ Auth Service
Handles **authentication & authorization**.

**Flow**
1. Client sends email & password
2. Credentials are validated
3. JWT token is generated
4. Token is used for all protected APIs

**Tech**
- Spring Boot
- JWT

---

### 3️⃣ Patient Service (Core Service)
Main business service for patient management.

**Features**
- Create patient
- Update patient
- Delete patient
- Get all patients

**On Patient Creation**
- Publishes event to Kafka topic `patient`
- Makes gRPC call to Billing Service
- Acts as:
  - Kafka Producer
  - gRPC Client

**Tech**
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Kafka
- gRPC

---

### 4️⃣ Billing Service
Handles billing account creation.

**Flow**
- Runs as a gRPC server
- Receives request from Patient Service
- Automatically creates billing account

**Tech**
- Spring Boot
- gRPC
- Protobuf

---

### 5️⃣ Notification Service
Handles user notifications.

**Flow**
- Listens to Kafka topic `patient`
- On patient creation:
  - Consumes event
  - Sends welcome email via Gmail SMTP

**Tech**
- Spring Boot
- Kafka Consumer
- SMTP (Gmail)

---

### 6️⃣ Analytics Service
Responsible for analytics and monitoring.

**Flow**
- Consumes patient creation events from Kafka
- Extracts analytics data
- Publishes custom metrics to Prometheus

**Current Metrics**
- `patients_by_age_group`

**Visualization**
- Metrics visualized using Grafana dashboards

**Tech**
- Spring Boot
- Kafka
- Micrometer
- Prometheus
- Grafana

---

## Event-Driven Architecture (Kafka)

- **Topic**: `patient`
- **Producer**: Patient Service
- **Consumers**:
  - Notification Service
  - Analytics Service
- Each service uses a **different consumer group**, ensuring:
  - Independent consumption
  - Loose coupling
  - Scalability

---

## Security
- JWT-based authentication
- Token issued by Auth Service
- API Gateway validates JWT on each request

---

## Monitoring & Observability

### Prometheus
- Scrapes metrics from services via `/actuator/prometheus`

### Grafana
- Connected to Prometheus datasource
- Dashboards for:
  - Patient age group analytics
  - System-level metrics

---

## Docker & Containerization

- Each service runs in its own Docker container
- Kafka, PostgreSQL, Prometheus & Grafana are containerized
- Services communicate over a Docker internal network
- Enables production-like local setup

---

## Tech Stack

| Category | Technologies |
|-------|-------------|
| Backend | Spring Boot |
| Database | PostgreSQL |
| Messaging | Apache Kafka |
| Inter-Service | gRPC, Protobuf |
| Security | JWT |
| Monitoring | Prometheus, Grafana |
| Containerization | Docker |
| Testing | Postman |

---

## Key Highlights
- Secure JWT-based API access
- Event-driven microservices using Kafka
- gRPC for efficient inter-service calls
- Production-grade monitoring & dashboards
- Fully Dockerized system

---

## Author
**Anurag Sharma**

---
