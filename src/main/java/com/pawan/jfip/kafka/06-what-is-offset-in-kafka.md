# 06 - What is Offset in Kafka?

# Definition

In Apache Kafka, Offset is the position number of a message inside a partition.

---

# Example

```text id="h7mjro"
Offset 0 → OrderCreated
Offset 1 → PaymentSuccess
Offset 2 → InventoryUpdated
```

Each message gets its own number.

---

# Why Offset is Used?

Kafka uses offset to know:

✅ Which message consumer already read
✅ From where consumer should continue next

---

# Simple Example

Consumer already read:

```text id="ubn9l9"
Offset 0
Offset 1
```

Next time it starts from:

```text id="8l5fbd"
Offset 2
```

---

# Real-Time Analogy

Offset is like:

# Page Number in a Book

If you stopped at page 20,

next time you start from page 21.

---

# Interview One-Line Answer

> Offset in Kafka is the unique position number of a message inside a partition, used to track message reading progress.
