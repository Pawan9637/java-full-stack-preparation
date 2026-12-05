This is one of the **highest probability Microservices questions** because it directly leads to **Saga Pattern**, which interviewers love to ask.

# ✅ 19-how-do-you-maintain-data-consistency-in-microservices.md

## Interview Ready Answer (5 Years Experience)

> In microservices, each service usually has its own database, so we cannot use traditional distributed transactions across services. To maintain data consistency, we typically follow the Eventual Consistency approach using asynchronous communication through Kafka.
>
> For business transactions spanning multiple services, we use the Saga Pattern. Each service completes its local transaction and publishes an event. If any step fails, compensating transactions are executed to roll back the previously completed operations.
>
> We also use idempotency to avoid duplicate processing and ensure reliable event handling. Combined with Kafka retries and DLQ mechanisms, this helps maintain consistency across services.

---

# 🔥 Short Version (30 Seconds)

> We maintain data consistency using Eventual Consistency, Saga Pattern, Kafka events, compensating transactions, and idempotent consumers. Instead of distributed transactions, each service performs a local transaction and communicates through events.

---

# 🎯 Real-Time Example

Suppose a customer places an order.

### Services Involved

```text
Order Service
Payment Service
Inventory Service
```

---

### Step 1

Order created.

```text
Order Service
      ↓
Save Order
      ↓
Publish Event
```

---

### Step 2

Payment processed.

```text
Payment Service
      ↓
Payment Success
      ↓
Publish Event
```

---

### Step 3

Inventory updated.

```text
Inventory Service
      ↓
Reduce Stock
```

---

### Problem

Inventory update fails.

```text
Order Created ✅
Payment Done ✅
Inventory Failed ❌
```

Now data becomes inconsistent.

---

# ✅ Solution Using Saga Pattern

Compensating Transaction:

```text
Inventory Failed
      ↓
Cancel Payment
      ↓
Cancel Order
```

System returns to a consistent state.

---

# 🔥 What Interviewers Expect

When they ask:

> How do you maintain data consistency?

They expect these keywords:

```text
Saga Pattern
Eventual Consistency
Kafka
Compensating Transaction
Idempotency
DLQ
```

---

# ❌ Wrong Answer

Many candidates say:

> "We use @Transactional."

Interviewer immediately knows:

```text
@Transactional
      ↓
Single Database Only
```

It does not solve transactions across multiple microservices.

---

# ⭐ Best One-Line Answer

> In microservices, data consistency is maintained using Eventual Consistency, Saga Pattern, Kafka events, compensating transactions, and idempotent processing instead of distributed database transactions.

---

# 🔥 Interview Trap

If interviewer asks:

> Why not use @Transactional across microservices?

Answer:

> @Transactional works only within a single service/database transaction. In microservices, since each service owns its own database, we use Saga Pattern and Eventual Consistency instead of distributed transactions.

This follow-up is asked very frequently after this question.
