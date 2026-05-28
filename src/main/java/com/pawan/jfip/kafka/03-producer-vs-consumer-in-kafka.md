# 03 - Producer vs Consumer in Kafka

# What is Producer?

Producer is a service/application that:

✅ Sends messages/events to Kafka.

---

# Example

Order Service sends:

```text id="q3kffu"
OrderCreated
```

to Kafka topic.

Here:

```text id="7y9f2n"
Order Service = Producer
```

---

# Producer Flow

```text id="s0g79p"
Producer
   ↓
Kafka Topic
```

---

# What is Consumer?

Consumer is a service/application that:

✅ Reads messages/events from Kafka.

---

# Example

Payment Service reads:

```text id="y9u6qq"
OrderCreated
```

from Kafka topic.

Here:

```text id="lhm9t0"
Payment Service = Consumer
```

---

# Consumer Flow

```text id="9j4m5p"
Kafka Topic
    ↓
 Consumer
```

---

# Real-Time Example

```text id="7h6xut"
Order Service
    ↓ publish
OrderCreated Event
    ↓
Kafka Topic
    ↓ consume
Payment Service
```

---

# Simple Difference

| Producer          | Consumer         |
| ----------------- | ---------------- |
| Sends messages    | Reads messages   |
| Publishes events  | Consumes events  |
| Writes into topic | Reads from topic |
| Data Sender       | Data Receiver    |

---

# Important Point

One Kafka topic can have:

✅ Multiple Producers
✅ Multiple Consumers

---

# Example

```text id="kv8f8o"
Order Service  → Kafka Topic
Payment Service → Kafka Topic

Kafka Topic → Inventory Service
Kafka Topic → Notification Service
```

---

# Real-Time Analogy

## Producer

Like person sending courier.

---

## Consumer

Like person receiving courier.

---

# Interview One-Line Answer

> In Kafka, a Producer publishes messages to a topic, while a Consumer reads and processes messages from that topic.
