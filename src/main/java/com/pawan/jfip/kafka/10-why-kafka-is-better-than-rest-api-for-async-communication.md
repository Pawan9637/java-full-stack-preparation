# 10 - Why Kafka is Better Than REST API for Async Communication?

# REST API Communication

In REST:

```text id="snlqjv"
Order Service → Payment Service
```

Order Service directly calls Payment Service.

---

# Problems with REST for Async Communication

## 1. Tight Coupling

If Payment Service is down:

❌ Order Service affected

---

## 2. Waiting Time

REST usually waits for response.

```text id="d31h6x"
Request → Wait → Response
```

This increases response time.

---

## 3. Scalability Issues

Too many direct API calls increase load.

---

# Kafka Communication

With Kafka:

```text id="fjlwmu"
Order Service → Kafka → Payment Service
```

Order Service only publishes event.

Payment Service consumes later.

---

# Benefits of Kafka

## 1. Loose Coupling

Services do not directly depend on each other.

---

## 2. Asynchronous Communication

Producer does NOT wait for consumer response.

---

## 3. Better Scalability

Kafka handles millions of events efficiently.

---

## 4. Reliability

Kafka stores messages safely.

Even if consumer is down:

✅ Message can be processed later.

---

## 5. Multiple Consumers

Same event can be consumed by many services.

Example:

```text id="cnh97s"
OrderCreated
   ↓
Payment Service
Inventory Service
Notification Service
```

---

# Simple Difference

| REST API             | Kafka                     |
| -------------------- | ------------------------- |
| Direct communication | Event-based communication |
| Tight coupling       | Loose coupling            |
| Mostly synchronous   | Asynchronous              |
| Request/Response     | Publish/Consume           |
| Less scalable        | Highly scalable           |

---

# Real-Time Analogy

## REST API

Like phone call.

You wait until other person answers.

---

## Kafka

Like WhatsApp message.

You send message and continue your work.

Receiver can read later.

---

# Interview One-Line Answer

> Kafka is better than REST API for asynchronous communication because it provides loose coupling, message durability, scalability, and non-blocking event-driven communication between services.
