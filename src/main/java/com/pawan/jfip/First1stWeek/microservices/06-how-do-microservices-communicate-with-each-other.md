# ❓ How do Microservices communicate with each other?

## ✅ Interview Ready Answer

> Microservices communicate with each other using synchronous communication such as REST APIs or asynchronous communication such as Kafka, RabbitMQ, or other messaging systems. The choice depends on whether an immediate response is required.

---

# 🔥 One-Line Answer (Most Important)

> Microservices communicate either synchronously using REST APIs or asynchronously using messaging systems like Kafka.

---

# ✅ 1. Synchronous Communication (REST API)

In synchronous communication:

```text id="p4e6d1"
Service A
    ↓ Request
Service B
    ↓ Response
Service A waits
```

Example:

```text id="3g6mxa"
Order Service
      ↓
User Service
```

Order Service calls User Service API and waits for the response.

---

# ✅ Spring Boot Example

```java id="73k6ko"
RestTemplate
WebClient
Feign Client
```

are commonly used.

Most modern projects prefer:

```text id="s2c41u"
Feign Client
```

for service-to-service communication.

---

# ✅ 2. Asynchronous Communication (Kafka)

In asynchronous communication:

```text id="zj6k4e"
Service A
      ↓
Kafka Topic
      ↓
Service B
```

Service A does not wait for Service B.

---

# ✅ Example

```text id="8nkghv"
Order Created
      ↓
Kafka Event Published
      ↓
Payment Service Consumes Event
      ↓
Inventory Service Consumes Event
```

This is event-driven communication.

---

# ✅ Difference Between Both

| REST API           | Kafka             |
| ------------------ | ----------------- |
| Synchronous        | Asynchronous      |
| Waits for response | No waiting        |
| Tighter coupling   | Looser coupling   |
| Immediate response | Event-driven      |
| Request/Response   | Publish/Subscribe |

---

# ✅ Real Project Example

For your project, you can say:

> Most microservices communicated through REST APIs where one service called another service to fetch required data. For asynchronous communication, Kafka can be used to publish events and notify other services without waiting for a response.

---

# ✅ When to Use REST?

Use REST when:

```text id="jfxzq7"
Immediate Response Needed
```

Example:

```text id="kpn9t0"
Get User Details
Validate User
Fetch Dashboard Data
```

---

# ✅ When to Use Kafka?

Use Kafka when:

```text id="xhlqvr"
Response Not Needed Immediately
```

Example:

```text id="2f7qws"
Order Created
Email Notification
Audit Logging
Status Updates
```

---

# 🎯 Best Interview Answer (30 Seconds)

> Microservices communicate either synchronously using REST APIs or asynchronously using Kafka. REST is used when an immediate response is required, while Kafka is used for event-driven communication where services can process messages independently without waiting for each other.

---

# 🔥 Common Follow-Up Questions

After this, interviewers usually ask:

```text id="f5q8z1"
07-what-is-service-discovery.md
08-what-is-api-gateway.md
09-rest-vs-kafka-in-microservices.md
10-what-is-feign-client.md
```

These are very commonly asked after service communication.
