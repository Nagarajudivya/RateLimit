# 🚦 Distributed Rate Limiter

A high-performance **distributed API rate limiter** built with **Java**, **Spring Boot**, and **Redis**, implementing the **Token Bucket Algorithm** to control request traffic across multiple application instances.

This project demonstrates how distributed systems can prevent API abuse while allowing controlled traffic bursts using Redis as a centralized state store.

---

## 📌 Project Overview

Traditional in-memory rate limiting fails in horizontally scaled applications because each server maintains its own request count.

This project solves that problem by storing bucket state in **Redis**, ensuring consistent rate limiting across multiple application instances behind a load balancer.

---

## ✨ Features

- Token Bucket rate limiting algorithm
- Redis-backed distributed state management
- Configurable bucket capacity and refill rate
- HTTP 429 (Too Many Requests) response
- Retry-After response header
- Spring Boot Filter/Interceptor integration
- Unit and Integration Tests
- Supports burst traffic with controlled average request rate

---

## 🛠 Tech Stack

| Category | Technology |
|----------|------------|
| Language | Java 17 |
| Framework | Spring Boot |
| Database | Redis |
| Build Tool | Maven |
| Testing | JUnit |
| Version Control | Git & GitHub |

---

## 🏗 Architecture

```
                Client
                   │
                   ▼
          Spring Boot REST API
                   │
                   ▼
        Rate Limiting Filter
                   │
          Check Token Bucket
                   │
         ┌─────────┴─────────┐
         │                   │
         ▼                   ▼
  Token Available?       No Tokens
         │                   │
         ▼                   ▼
 Forward Request       HTTP 429 Response
         │
         ▼
 Redis Stores Bucket State
```

---

## ⚙ How the Token Bucket Algorithm Works

1. Every client is assigned a token bucket.
2. Each request consumes one token.
3. Tokens are automatically refilled at a configured rate.
4. If no tokens are available, the request is rejected.
5. Bucket information is stored in Redis, enabling distributed rate limiting across multiple instances.

---

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Maven
- Redis

### Start Redis

```bash
docker run -d --name redis -p 6379:6379 redis:latest
```

### Clone Repository

```bash
git clone https://github.com/<your-github-username>/demoRateLimiting.git
```

### Run Application

```bash
mvn spring-boot:run
```

Application starts at:

```
http://localhost:8080
```

---

## ⚙ Configuration

Example configuration:

```yaml
rate-limiter:
  capacity: 20
  refill-rate: 10

spring:
  data:
    redis:
      host: localhost
      port: 6379
```

---

## 📡 Example API Response

### Request within limit

```
HTTP/1.1 200 OK

X-RateLimit-Remaining: 15
```

### Rate limit exceeded

```
HTTP/1.1 429 Too Many Requests

Retry-After: 2
```

---

## 📂 Project Structure

```
demoRateLimiting
│
├── src/main/java
│   ├── config
│   ├── controller
│   ├── filter
│   ├── service
│   └── model
│
├── src/test/java
│
├── pom.xml
└── README.md
```

---

## 🧪 Testing

The project includes:

- Unit Tests
- Integration Tests
- Token Bucket validation
- Concurrent request scenarios
- Rate limit verification

---

## 📚 Key Learnings

- Distributed rate limiting concepts
- Token Bucket algorithm implementation
- Redis for shared state management
- Spring Boot Filters and Interceptors
- Atomic operations using Redis
- Building scalable backend middleware

---

## 🔮 Future Enhancements

- Sliding Window algorithm
- Fixed Window algorithm
- Per-user and per-endpoint rate limits
- Monitoring dashboard
- Docker Compose support
- Prometheus & Grafana metrics

---

## 👩‍💻 Author

**Divya Nagaraju**

Java Backend Developer

GitHub: https://github.com/Nagarajudivya

---

## 📄 License

This project is intended for learning and portfolio purposes.
