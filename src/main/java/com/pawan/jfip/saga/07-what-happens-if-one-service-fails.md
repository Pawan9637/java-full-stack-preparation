# 07 - What Happens if One Service Fails in Saga Pattern?

# Example Flow

Suppose we have:

1. Order Service
2. Payment Service
3. Inventory Service

---

# Normal Flow

## Step 1

Order Created ✅

---

## Step 2

Payment Success ✅

---

## Step 3

Inventory Update Failed ❌

---

# What Happens Now?

Saga Pattern detects failure.

Instead of automatic rollback:

❌ No global transaction rollback

Saga starts:

✅ Compensation Transactions

---

# Compensation Flow

## Payment Service

Refunds payment.

```text id="r4k7od"
Refund Payment
```

---

## Order Service

Cancels order.

```text id="g0k0bf"
Cancel Order
```

---

# Final Result

System becomes consistent again.

Meaning:

* No order
* No payment deduction
* No stock update

Everything reversed properly.

---

# Important Point

In Saga:

❌ Previous services are NOT automatically rolled back
✅ Each service performs its own undo operation

---

# Simple Flow Diagram

```text id="ax3tdq"
Create Order ✅
      ↓
Process Payment ✅
      ↓
Update Inventory ❌
      ↓
Refund Payment
      ↓
Cancel Order
```

---

# Interview One-Line Answer

> If one service fails in Saga Pattern, the saga triggers compensation transactions to undo previously completed successful operations and maintain system consistency.


------------------------------- Continue 13th Question with 7th one -----------------------------------------------------


13-what-happens-if-compensation-fails.md


# 13 - What Happens if Compensation Fails?

# Example

Suppose:

1. Order Created ✅
2. Payment Deducted ✅
3. Inventory Failed ❌

Now Saga starts compensation.

---

# Compensation Starts

## Step 1

Refund Payment

But refund also fails ❌

Example:

* Bank API down
* Network issue
* Timeout

---

# Problem

Now system becomes inconsistent because:

* Order failed
* Payment still deducted

---

# How Systems Handle This

Microservices do NOT stop permanently.

They use:

✅ Retry Mechanism
✅ Dead Letter Queue (DLQ)
✅ Manual Intervention
✅ Alerts & Monitoring

---

# 1. Retry Mechanism

System retries compensation automatically.

Example:

```text id="o04ryj"
Retry Refund Payment
```

after few seconds/minutes.

---

# 2. Dead Letter Queue (DLQ)

If retry fails many times:

Message goes to DLQ.

Developers/support team can investigate later.

---

# 3. Manual Fix

Sometimes support team manually:

* Refunds money
* Fixes database
* Reprocesses event

---

# Important Point

Saga provides:

✅ Eventual Consistency

NOT immediate perfect consistency.

---

# Real-World Understanding

Think about online shopping:

Sometimes refund takes:

* Few minutes
* Few hours
* Few days

Because compensation itself may fail temporarily.

---

# Interview One-Line Answer

> If compensation fails in Saga Pattern, the system usually retries the compensation, sends failed events to a Dead Letter Queue, or requires manual intervention to achieve eventual consistency.
