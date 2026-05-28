# 03 - Explain Saga Pattern with Real-Time Example

# What is Saga Pattern?

Saga Pattern is used in Microservices to manage transactions across multiple services.

Instead of:

❌ One global transaction

We use:

✅ Multiple local transactions
✅ Compensation actions if failure happens

---

# Real-Time Example → Online Shopping

Suppose user places an order.

There are 3 services:

1. Order Service
2. Payment Service
3. Inventory Service

---

# Flow

## Step 1 → Order Service

Creates Order

✅ Success

---

## Step 2 → Payment Service

Deducts Payment

✅ Success

---

## Step 3 → Inventory Service

Reduces Stock

❌ Failed

---

# Problem

Now:

* Order already created
* Payment already deducted
* Stock update failed

System becomes inconsistent.

---

# Saga Solution

Saga performs Compensation Transactions.

## Compensation Actions

### Payment Service

```text id="m4mf0j"
Refund Payment
```

### Order Service

```text id="n5d5s8"
Cancel Order
```

Now system becomes consistent again.

---

# Simple Flow Diagram

```text id="g0xotg"
Create Order  ✅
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

# Key Idea

Saga does NOT rollback automatically like:

```
@Transactional
```

Instead:

✅ Each service handles its own transaction
✅ Failure handled using compensation logic

---

# Interview One-Line Answer

> Saga Pattern is a microservices transaction management pattern where each service performs a local transaction, and if any step fails, previously completed steps are undone using compensation transactions.
