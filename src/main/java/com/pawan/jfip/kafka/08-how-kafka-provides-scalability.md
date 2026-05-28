# 08 - How Kafka Provides Scalability?

# What is Scalability?

Scalability means:

> Handling more traffic/load without performance issues.

---

# How Kafka Achieves Scalability?

Kafka mainly uses:

✅ Partitions
✅ Consumer Groups
✅ Multiple Brokers

---

# 1. Using Partitions

Kafka topic is divided into partitions.

Example:

```text id="4pkbif"
order-topic
   ↓
P1  P2  P3
```

Messages distributed across partitions.

This allows parallel processing.

---

# 2. Using Consumer Groups

Multiple consumers process messages together.

Example:

```text id="n7bl4w"
P1 → Consumer 1
P2 → Consumer 2
P3 → Consumer 3
```

So processing becomes faster.

---

# 3. Using Multiple Brokers

Kafka runs on multiple servers called brokers.

Example:

```text id="q8scl7"
Broker 1
Broker 2
Broker 3
```

Load gets distributed across servers.

---

# Real-Time Example

Suppose:

```text id="ls6k0o"
10 lakh orders per day
```

Single server cannot handle it efficiently.

Kafka distributes:

✅ Messages across partitions
✅ Consumers across groups
✅ Data across brokers

So system handles huge traffic smoothly.

---

# Real-Time Analogy

Like supermarket billing counters.

Instead of:

❌ One counter

We open:

✅ Multiple counters

Customers processed faster.

---

# Interview One-Line Answer

> Kafka provides scalability using partitions, consumer groups, and multiple brokers, allowing parallel processing and distributed load handling.
