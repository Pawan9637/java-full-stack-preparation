# 07 - What is Consumer Group in Kafka?

# Definition

In Apache Kafka, Consumer Group is a group of consumers working together to read messages from a topic.

---

# Why Consumer Group is Used?

It helps in:

✅ Parallel processing
✅ Faster message consumption
✅ Scalability

---

# Example

Suppose topic has many messages.

Instead of one consumer:

```text id="f9qz57"
Consumer 1
```

we can use:

```text id="16v0fw"
Consumer 1
Consumer 2
Consumer 3
```

All work together as one group.

---

# Important Point

In same consumer group:

✅ One message is consumed by only one consumer.

This avoids duplicate processing.

---

# Simple Flow

```text id="rgrjgw"
Kafka Topic
   ↓
Consumer Group
 ↙   ↓   ↘
C1   C2   C3
```

Messages distributed among consumers.

---

# Real-Time Example

Suppose:

```text id="9vqlit"
1000 Orders
```

If only one consumer processes:

❌ Slow

With consumer group:

```text id="gt5gb0"
Consumer 1 → 300 Orders
Consumer 2 → 300 Orders
Consumer 3 → 400 Orders
```

Processing becomes faster.

---

# Real-Time Analogy

Consumer group is like:

# Team Work

Instead of one person doing all work,

multiple people share work.

---

# Interview One-Line Answer

> Consumer Group in Kafka is a group of consumers that work together to consume messages from a topic in parallel for better scalability and performance.
