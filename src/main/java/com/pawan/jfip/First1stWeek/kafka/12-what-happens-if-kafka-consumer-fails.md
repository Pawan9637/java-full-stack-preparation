# ❓ What happens if Kafka Consumer fails?

## ✅ Interview Ready Answer

> If a Kafka consumer fails before committing the offset, Kafka does not mark the message as consumed. When the consumer restarts or another consumer in the same consumer group takes over, Kafka reprocesses the message from the last committed offset. This helps prevent message loss.

---

# 🔥 One-Line Answer (Most Important)

> If a consumer fails before offset commit, Kafka re-delivers the message from the last committed offset to avoid data loss.

---

# ✅ Simple Flow


Consumer reads message
        ↓
Processing starts
        ↓
Consumer crashes before offset commit
        ↓
Kafka does NOT mark message as consumed
        ↓
Message is read again after restart/rebalance


---

# ✅ Important Concept

Kafka tracks:

```text id="xly6ea"
Offset
```

NOT whether processing completed successfully.

So:

* Offset committed ✅ → Kafka assumes processed
* Offset NOT committed ❌ → Kafka sends message again

---

# 🔥 Follow-Up Question They Ask

## ❓ What problem can happen here?

Answer:

```text id="n8s4m0"
Duplicate message processing
```

Because same message may be consumed again.

---

# ✅ Real Industry Solution

To avoid duplicates:

* manual offset commit
* idempotency
* retry mechanism
* Dead Letter Queue (DLQ)

---

# ✅ Small Practical Example

```text id="kg3j2f"
Order Service sends event
        ↓
Payment Consumer reads event
        ↓
Consumer crashes before saving DB changes
        ↓
Kafka re-sends event after restart
```

This ensures:
✅ no data loss

But may cause:
⚠ duplicate processing

---

# 🔥 Important Interview Understanding

Kafka prioritizes:

```text id="89ol3s"
No Data Loss
```

over:

```text id="aaxg4x"
No Duplicate Processing
```

That is why duplicate handling becomes application responsibility.
