# 04 - What is Compensation Transaction?

# Definition

Compensation Transaction means:

> Undoing the previously completed operation when a failure happens in Saga Pattern.

It acts like a rollback in Microservices.

---

# Real-Time Example

Suppose:

## Step 1

Order Created ✅

---

## Step 2

Payment Deducted ✅

---

## Step 3

Inventory Update Failed ❌

---

# Now What Happens?

Since payment already deducted:

Saga triggers Compensation Transactions.

---

# Compensation Actions

## Payment Service

```text id="ffebl0"
Refund Payment
```

## Order Service

```text id="9w1k9n"
Cancel Order
```

Now system becomes consistent again.

---

# Simple Understanding

Normal Transaction:

```text id="m4l2mw"
Rollback Automatically
```

Microservices Saga:

```text id="1fnp79"
Undo Manually using Compensation Transaction
```

---

# Important Point

Compensation transaction is:

❌ NOT automatic rollback
✅ A separate business action to reverse previous work

---

# Interview One-Line Answer

> Compensation Transaction is a reverse operation used in Saga Pattern to undo previously successful
   transactions when a later step fails.
