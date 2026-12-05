# Why Saga Pattern Was Introduced in Microservices?

## In Monolithic Application

In monolithic architecture:

* All modules are inside one application
* Mostly connected to one database

Example:

```text id="4f9m4g"
Order Module
Payment Module
Inventory Module
        ↓
   Single Database
```

So if customer places order:

```text id="8a4czv"
Create Order
    ↓
Deduct Payment
    ↓
Reserve Inventory
```

Everything happens inside one transaction.

If inventory fails:

```text id="2p1j7s"
ROLLBACK
```

Entire transaction gets rolled back automatically using:

```java id="6o9d3h"
@Transactional
```

So:

* payment rollback
* order rollback
* everything rollback automatically

Because:

* same application
* same database
* same transaction manager

Very easy to manage consistency.

---

# Problem in Microservices

In microservices architecture:

```text id="7v7t2n"
Order Service      → Order DB
Payment Service    → Payment DB
Inventory Service  → Inventory DB
```

Now every service has:

* separate application
* separate database

Suppose flow is:

```text id="mh5j4o"
Order Created
    ↓
Payment Deducted
    ↓
Inventory Failed
```

Now problem is:

* Payment already committed in Payment DB
* Order already committed in Order DB
* Inventory failed in Inventory DB

Now normal rollback will NOT work.

Because:

* no single transaction
* no common database
* no shared transaction manager

This creates data inconsistency.

---

# Why Saga Pattern Was Introduced

Saga Pattern was introduced to solve this distributed transaction problem in microservices.

Instead of one global transaction:

* every service performs its own local transaction
* services communicate using events (Kafka/RabbitMQ)
* if any service fails, compensation logic is triggered

---

# Saga Flow Diagram

```text id="gl0kt0"
Order Service
(Create Order)
        ↓
Kafka Event → ORDER_CREATED
        ↓
Payment Service
(Deduct Amount)
        ↓
Kafka Event → PAYMENT_SUCCESS
        ↓
Inventory Service
(Reserve Stock)
        ↓
FAILED
        ↓
Kafka Event → INVENTORY_FAILED
        ↓
Payment Service
(Refund Amount)
        ↓
Order Service
(Cancel Order)
```

---

# Easy Interview Closing

“In monolithic applications, rollback is easy because everything works inside one database transaction using `@Transactional`.

But in microservices, every service has separate database, so distributed rollback becomes difficult.

Saga Pattern solves this problem using event-driven communication and compensation logic to maintain consistency between services.”
