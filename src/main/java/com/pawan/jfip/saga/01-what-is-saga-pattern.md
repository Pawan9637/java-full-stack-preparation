# What is Saga Pattern?

## Simple Definition

Saga Pattern is used in microservices to maintain data consistency when one business operation involves multiple services and databases.

Instead of one global transaction, every service performs its own local transaction.
If any service fails, previous successful operations are rolled back using compensation transactions.

---

## Practical Example

Suppose customer places an order.

Now multiple services are involved:

* Order Service
* Payment Service
* Inventory Service

Flow:

* Order created successfully
* Payment deducted successfully
* Inventory failed because stock not available

Now system becomes inconsistent.

So Saga Pattern handles this by triggering compensation logic:

* Refund payment
* Cancel order

This maintains consistency between services.

---

## Easy Interview Roadmap To Remember


Order Created
    ↓
Payment Success
    ↓
Inventory Failed
    ↓
Refund Payment
    ↓
Cancel Order
```

----------------------------------------------------------------------------------------------------------------

--------------- This Part is Important: For Interview, but above it will give you understanding ----------------


## One-Line Interview Closing

“So basically Saga Pattern helps us to manage distributed transactions  in microservices using event-driven communication and compensation logic.”


Explaination is here:

“So basically Saga Pattern helps us to manage distributed transactions ---> (for example --> order service, payment servive all this get manage)
  in microservices using event-driven communication ---------> (using kafka) 
  and compensation logic.” ---------> ( such as refund amount, cancel the order)
