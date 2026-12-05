# ❓ How do you maintain message ordering in Kafka?

## ✅ Interview Ready Answer

> In Apache Kafka, message ordering is guaranteed only within a partition. To maintain ordering, related messages are sent to the same partition using the same partition key, such as order ID or customer ID. Kafka then stores and delivers those messages in sequence.

---

# 🔥 One-Line Answer (Most Important)

> Kafka maintains message ordering by sending related messages with the same key to the same partition.

---

# ✅ Important Interview Concept

Kafka guarantees ordering:
✅ within a partition
❌ across multiple partitions

This is VERY important.

---

# ✅ Simple Example

Suppose:

```text id="fq7sfx"
Order ID = 101
```

Events:

```text id="h02f6g"
Order Created
Payment Completed
Shipment Started
```

All these events should go to:

```text id="7z6l1p"
same partition
```

So order remains correct.

---

# ✅ How Kafka Decides Partition

Producer sends:

```java id="8i8cml"
kafkaTemplate.send("order-topic", orderId, message);
```

Here:

```text id="pj8u6p"
orderId = partition key
```

Kafka hashes the key and sends all same-key messages to same partition.

---

# ✅ Simple Flow

```text id="jq4d76"
Same Key
   ↓
Same Partition
   ↓
Same Sequence
   ↓
Ordering Maintained
```

---

# ❌ What Breaks Ordering?

Ordering may break if:

* messages go to different partitions
* random keys are used
* multiple producers send unordered events

---

# ✅ Real-Time Example

```text id="ktbtyx"
Bank Transaction Events
```

For same account:

* debit
* credit
* balance update

must happen in order.

So:

```text id="gj3q2z"
accountId used as partition key
```

---

# 🔥 Follow-Up Question They Ask

## ❓ Is ordering guaranteed in Kafka?

Best Answer:

> Yes, Kafka guarantees ordering only within a single partition, not across multiple partitions.
