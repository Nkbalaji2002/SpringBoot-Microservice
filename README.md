# Spring Boot Microservices – Student Management System

A Student Management System built using **Spring Boot Microservices Architecture**, demonstrating service registration, service discovery, and centralized API routing using Spring Cloud and Netflix Eureka.

## Architecture

The application consists of the following services:

- **Service Registry (Eureka Server):** Registers and maintains the list of available microservices.
- **Student Service:** Handles student-related operations.
- **Department Service:** Handles department-related operations.
- **API Gateway:** Acts as a single entry point and routes client requests to the appropriate microservice.

### Architecture Diagram

```mermaid
flowchart TD
    Client[Client]
    Gateway[API Gateway]
    Registry[Service Registry - Eureka]
    Student[Student Service]
    Department[Department Service]

    Client --> Gateway

    Student <--> Registry
    Department <--> Registry
    Gateway <--> Registry

    Gateway --> Student
    Gateway --> Department
```

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming Language |
| Spring Boot 4 | Backend Framework |
| Spring Cloud | Microservices Infrastructure |
| Netflix Eureka | Service Discovery |
| Spring Cloud Gateway | API Gateway |

## Project Structure

```text
student-management-system/
│
├── service-registry/
│
├── student-service/
│
├── department-service/
│
├── api-gateway/
│
└── README.md
```

## Features

- Microservices-based application architecture.
- Centralized service registration using Eureka Server.
- Dynamic service discovery.
- Independent Student and Department services.
- Centralized request routing through API Gateway.
- Communication between distributed services through service discovery.

## Prerequisites

Make sure the following tools are installed:

- Java 25
- Maven
- Git
- IDE (IntelliJ IDEA / Spring Tool Suite / VS Code)
- Postman (for API testing)

## Installation and Setup

### 1. Clone the Repository

```bash
git clone <YOUR_REPOSITORY_URL>
```

```bash
cd student-management-system
```

### 2. Start the Service Registry

Run the Service Registry application first.

### 3. Start the Student Service

Run the Student Service application.

### 4. Start the Department Service

Run the Department Service application.

### 5. Start the API Gateway

Run the API Gateway application.

**Note:** Start the Service Registry before the other services so they can register with Eureka.

## Service Communication

The API Gateway provides a centralized entry point for accessing the Student and Department services.

Each microservice registers itself with the Eureka Service Registry, allowing the API Gateway to discover and route requests to the appropriate service.

## Future Enhancements

- Implement centralized configuration using Spring Cloud Config.
- Implement distributed tracing.
- Integrate centralized logging.
- Implement fault tolerance using Resilience4j.
- Add authentication and authorization using Spring Security.

## Author

Developed as a hands-on project to understand and implement Spring Boot Microservices Architecture.