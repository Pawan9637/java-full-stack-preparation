# 02 - Why Not Use `@Transactional` in Microservices?

## In Monolithic Application

```java
@Transactional
public void placeOrder() {
    saveOrder();
    payment();
    updateStock();
}
```

If any step fails:

✅ Everything rollback automatically

Because all are inside:

- Same Application
- Same Database
- Same Transaction

---

# Problem in Microservices

In Microservices:

- Order Service → Own DB
- Payment Service → Own DB
- Inventory Service → Own DB

Now one transaction cannot manage all services together.

---

# Example Flow

## Success Flow

1. Order Created ✅
2. Payment Success ✅

## Failure Happens

3. Inventory Failed ❌

Problem:

- Order already saved
- Money already deducted

Now Spring cannot rollback everything using:

```java
@Transactional
```

Because it works only for:

✅ Single Service  
✅ Single Database

---

# Why Not Use Distributed Transaction (2PC)?

Because it is:

- Slow
- Complex
- Blocking
- Hard to Scale

So modern microservices avoid it.

---

# Solution → Saga Pattern

Instead of one global transaction:

Each service performs:

✅ Local Transaction

If failure happens:

✅ Compensation Transaction

Example:

- Refund Payment
- Cancel Order

---

# Interview One-Line Answer

> `@Transactional` works only within a single service and database. In microservices, each service has its own database,
   so we use Saga Pattern with compensation transactions instead of distributed transactions.
