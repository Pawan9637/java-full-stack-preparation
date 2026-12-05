# ❓ How do you handle duplicate events in Kafka?

## ✅ Interview Ready Answer

> In Apache Kafka, duplicate events can occur because Kafka follows at-least-once delivery. To handle duplicates, we implement idempotency by using unique event IDs, database constraints, or checking whether the event has already been processed before executing business logic.

---

# 🔥 One-Line Answer (Most Important)

> Duplicate Kafka events are handled using idempotency by tracking processed event IDs and avoiding repeated processing.

---

# ✅ Why Duplicate Events Happen

Duplicate messages may occur because of:

* consumer crash before offset commit
* retries
* network failures
* rebalance
* producer retries

Kafka prioritizes:

```text id="a5e2sx"
No Data Loss
```

so duplicate delivery is possible.

---

# ✅ Common Industry Approaches

## 1️⃣ Unique Event ID Check

Every event contains:

```json id="7kq8f4"
{
  "eventId": "EVT101"
}
```

Before processing:

* check if already processed
* if yes → ignore

---

## 2️⃣ Database Unique Constraint

Use:

* primary key
* unique constraint

to prevent duplicate inserts.

---

## 3️⃣ Idempotent Business Logic

Instead of:

```text id="eq9vh5"
Create new order
```

Use:

```text id="9mwwyb"
Update existing order if already present
```

---

# ✅ Simple Flow

```text id="epfcd5"
Kafka message received
        ↓
Check event already processed?
        ↓
YES → Ignore
NO  → Process event
```

---

# ✅ Real-Time Example

```text id="p4k0x3"
Payment Success Event
```

If same event comes twice:
❌ payment should NOT be processed twice

So we validate:

```text id="vwkp1m"
transactionId already processed?
```

---

# 🔥 Important Interview Understanding

Kafka itself does NOT automatically remove duplicates at consumer side.

Duplicate handling is mainly:

```text id="sjax55"
application responsibility
```

---

# 🔥 Follow-Up Question They May Ask

## ❓ Difference between idempotency and duplicate handling?

Answer:

> Duplicate handling is the overall strategy to avoid repeated processing, while idempotency is one of the techniques used to achieve it.
