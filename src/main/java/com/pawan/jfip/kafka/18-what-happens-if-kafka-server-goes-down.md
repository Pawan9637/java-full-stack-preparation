# ❓ What happens if Kafka server goes down?

## ✅ Interview Ready Answer

> In Apache Kafka, if one Kafka broker/server goes down, Kafka automatically uses replicated copies of partitions available on other brokers. A follower replica becomes the new leader, and producers/consumers continue working with minimal interruption. This provides fault tolerance and high availability.

---

# 🔥 One-Line Answer (Most Important)

> If a Kafka broker goes down, another replica becomes leader automatically, allowing Kafka to continue without data loss.

---

# ✅ Important Concept

Kafka avoids failures using:

```text id="2sj4e8"
Replication
```

Each partition can have:

* leader replica
* follower replicas

stored on different brokers.

---

# ✅ Simple Flow

```text id="v72elg"
Broker 1 (Leader)
Broker 2 (Follower)
Broker 3 (Follower)
```

If:

```text id="q9u4dq"
Broker 1 crashes
```

Then:

```text id="vrcg1v"
Broker 2 becomes new leader
```

Consumers/producers reconnect automatically.

---

# ✅ Real-Time Understanding

Without replication:
❌ messages may be lost

With replication:
✅ system continues running

This is why Kafka is fault tolerant.

---

# ✅ What Happens Temporarily?

During broker failure:

* small delay may happen
* rebalance may happen
* leader election happens

But Kafka recovers automatically.

---

# 🔥 Important Interview Understanding

If:

```text id="tvh7k6"
all replicas fail
```

then:
❌ data may become unavailable

So proper:

* replication factor
* cluster setup

is important in production.

---

# ✅ Real Example

Suppose:

```text id="ny6o3m"
Replication Factor = 3
```

Then:

* same partition stored on 3 brokers
* if 1 broker fails → Kafka still works

---

# 🔥 Follow-Up Question They Ask

## ❓ How does Kafka provide fault tolerance?

Answer:

> Kafka provides fault tolerance using partition replication and automatic leader election when brokers fail.
