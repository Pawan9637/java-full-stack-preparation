# 02 - Why Kafka is Used in Microservices?

# Problem in Microservices

In Microservices, many services need to communicate.

Example:

* Order Service
* Payment Service
* Inventory Service
* Notification Service

If services directly call each other:

```text id="2b0t5y"
Order Service → Payment Service
```

then problems occur.

---

# Problems with Direct Communication

## 1. Tight Coupling

If Payment Service is down:

❌ Order Service also affected

---

## 2. Slow Response

Order Service must wait for response.

This increases response time.

---

## 3. Difficult Scalability

Too many direct API calls increase load.

---

# Why Kafka is Used?

Kafka solves these problems using:

✅ Asynchronous Communication
✅ Event-Driven Architecture
✅ Loose Coupling

---

# Real-Time Example

## Step 1

Order Service creates order.

Instead of directly calling Payment Service:

It publishes event to Kafka.

```text id="85kq3d"
OrderCreated
```

---

## Step 2

Payment Service consumes event from Kafka.

Processes payment.

---

## Step 3

Notification Service also consumes same event.

Sends email/SMS.

---

# Important Point

Order Service does NOT know:

* Who consumes event
* How many consumers exist
* Whether consumer is running or not

Kafka handles everything.

---

# Benefits of Kafka in Microservices

## 1. Loose Coupling

Services become independent.

---

## 2. Asynchronous Processing

Producer does not wait for consumer response.

---

## 3. Scalability

Kafka handles millions of messages easily.

---

## 4. Fault Tolerance

Kafka stores messages safely.

If consumer is down:

✅ Message can be processed later.

---

## 5. Real-Time Processing

Events processed immediately.

---

# Simple Flow

```text id="z29v8g"
Order Service
      ↓
     Kafka
   ↙   ↓   ↘
Payment Inventory Notification
 Service  Service   Service
```

---

# Interview One-Line Answer

> Kafka is used in microservices to enable asynchronous, scalable, and loosely coupled communication between services using event-driven architecture.
