# 09 - How Services Communicate Using Kafka?

# Basic Idea

In Apache Kafka, services communicate using:

✅ Events/Messages
✅ Topics

instead of direct API calls.

---

# Flow

## Step 1 → Producer Sends Event

Order Service creates order and publishes event.

```text id="2xhz5e"
OrderCreated
```

to Kafka topic.

---

## Step 2 → Kafka Stores Event

Kafka stores message inside topic.

Example:

```text id="a8tw0x"
order-topic
```

---

## Step 3 → Consumer Reads Event

Payment Service consumes event from topic.

Processes payment.

---

# Simple Flow Diagram

```text id="0aw6ae"
Order Service
    ↓ publish
Kafka Topic
    ↓ consume
Payment Service
```

---

# Real-Time Example

Suppose customer places order.

## Order Service

Publishes:

```text id="2wztoc"
OrderCreated
```

---

## Payment Service

Consumes event and processes payment.

Then publishes:

```text id="bn1wjn"
PaymentSuccess
```

---

## Notification Service

Consumes `PaymentSuccess`

Sends email/SMS.

---

# Important Point

Services do NOT directly call each other.

Kafka acts like middleman.

So services become:

✅ Loosely Coupled
✅ Asynchronous
✅ Independent

---

# Real-Time Analogy

Like WhatsApp group.

One person sends message.

Everyone interested can read it later.

---

# Interview One-Line Answer

> In Kafka, services communicate by publishing and consuming events through topics, enabling asynchronous and loosely coupled communication between microservices.
