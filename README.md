# Spring Boot Kafka Event-Driven Application

A hands-on project demonstrating event-driven communication using **Spring Boot and Apache Kafka**. This project implements a Kafka Producer and Consumer to publish and process order events asynchronously.

It also demonstrates Kafka topics, partitions, consumer groups, multiple consumer instances, and application monitoring using Spring Boot Actuator.

## 🚀 Technologies Used

- Java 21
- Spring Boot 4.2.0
- Apache Kafka 4.4.0
- Docker & Docker Compose
- Spring Kafka
- Spring Boot Actuator
- Swagger / OpenAPI
- Maven

## ✨ Features

- Publish order events through a REST API.
- Generate unique order IDs for orders.
- Send order events asynchronously using `KafkaTemplate`.
- Serialize and deserialize JSON messages.
- Create a Kafka topic with three partitions.
- Consume messages using `@KafkaListener`.
- Understand Kafka consumer groups and partition assignments.
- Run multiple Spring Boot application instances.
- Observe consumer group rebalancing.
- Monitor application health using Spring Boot Actuator.
- Run Kafka and Kafka UI using Docker Compose.


## 📋 Requirements

Make sure the following software is installed before running this project.

| Software | Requirement | Purpose |
|---|---|---|
| Java JDK | 21 | Run the Spring Boot application |
| Apache Maven | 3.9+ | Build and manage dependencies |
| Docker Desktop | Latest stable version | Run Kafka and Kafka UI |
| Postman | Optional | Test REST API endpoints |
| Git | Latest stable version | Version control |

