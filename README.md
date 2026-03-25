# 🚀 Aviation API Wrapper Microservice

## 📌 Overview
This project is a Spring Boot microservice that retrieves airport information using an ICAO code by integrating with a public aviation data API.

The service is designed with a focus on:
- Scalability
- Resilience
- Clean architecture
- Testability

---

## ⚙️ Tech Stack
- Java 17
- Spring Boot
- Spring Web + WebClient
- Resilience4j (Retry + Circuit Breaker)
- Maven
- JUnit + Mockito

---

## ▶️ Setup & Run Instructions

### ✅ Prerequisites
- Java 17+
- Maven 3.8+

### ▶️ Run the Application

mvn clean install  
mvn spring-boot:run  

Application will start at:
http://localhost:8080

### 🔍 Sample API Call
GET /api/v1/airports/{icao}

Example:
http://localhost:8080/api/v1/airports/KJFK

---

## 🧪 Running Tests

mvn test

### ✔ Notes on Testing
- External API calls are mocked using @MockBean
- Ensures deterministic results and faster execution

---

## 🏗️ Architecture & Design Decisions

### 🔹 Layered Architecture
Controller → Service → Provider (Client) → External API

### Components:
- Controller: Handles HTTP requests
- Service: Business logic + resilience
- Provider Interface: Abstraction for external APIs
- Client Implementation: Calls Aviation API

---

## 🔹 Extensibility
The system uses an abstraction (AirportProvider) to allow easy replacement of external providers.

---

## 🔹 Scalability
- Stateless service design
- Clear separation of concerns
- Ready for horizontal scaling

---

## 🛡️ Resilience Strategy
Implemented using Resilience4j:
- Retry for transient failures
- Circuit Breaker to prevent cascading failures
- Fallback for controlled degradation

---

## ⚠️ Error Handling
- Global exception handling using @RestControllerAdvice
- External API failures → 503 Service Unavailable
- Invalid responses → 500 Internal Server Error
- Defensive null-safe mapping

---

## 🧠 Assumptions
- External API may be unstable
- Only ICAO lookup is required
- No authentication required
- API response may vary

