# ❓ How do you handle retries in Kafka?

## ✅ Interview Ready Answer

> In Apache Kafka, retries are handled when message processing fails at the consumer side. If an exception occurs before offset commit, Kafka can reprocess the same message. In Spring Boot, retries are commonly implemented using retry topics, retry mechanisms with backoff, or Dead Letter Queue (DLQ) for failed messages after multiple retry attempts.

---

# 🔥 One-Line Answer (Most Important)

> Kafka retries failed messages by reprocessing uncommitted offsets, and after repeated failures messages are moved to a DLQ.

---

# ✅ Simple Flow

```text id="8zh8t3"
Consumer reads message
        ↓
Processing fails
        ↓
Retry happens
        ↓
If success → commit offset
        ↓
If retry limit exceeded → move to DLQ
```

---

# ✅ Practical Spring Boot Understanding

In Spring Kafka, retries are usually handled using:

* `@RetryableTopic`
* Retry Topics
* Backoff strategy
* Dead Letter Topic (DLT)

---

# ✅ Small Example

```java id="g65s75"
@RetryableTopic(attempts = "3")
@KafkaListener(topics = "order-topic")
public void consume(String msg) {
    process(msg);
}
```

Meaning:

* Kafka retries message 3 times
* If still failing → sends to DLT/DLQ

---

# 🔥 Why Retries Are Needed

Temporary failures may happen because of:

* DB down
* network issue
* external API failure
* timeout
* service unavailable

Retries help recover automatically.

---

# ✅ Very Important Interview Point

Retries should NOT be infinite because:

* system overload
* duplicate processing
* stuck consumers

So after retry limit:

```text id="j90z4w"
DLQ (Dead Letter Queue)
```

is used.

---

# 🔥 Follow-Up Question They May Ask

## ❓ What happens if retries also fail?

Answer:

> Message is moved to Dead Letter Queue (DLQ) for later analysis and manual handling.
