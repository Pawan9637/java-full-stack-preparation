# 05 - Choreography vs Orchestration

# 1. Choreography Saga

In Choreography:

❌ No central controller

Each service communicates using:

✅ Events
✅ Message Broker (Kafka/RabbitMQ)

Every service knows what to do next.

---

# Flow Example

```text id="5x8mmo"
Order Created Event
        ↓
Payment Service listens & processes payment
        ↓
Payment Success Event
        ↓
Inventory Service listens & updates stock
```

Each service reacts to events.

---

# Advantages

✅ Loose Coupling
✅ Easy for small systems
✅ Highly scalable

---

# Disadvantages

❌ Hard to track flow
❌ Debugging becomes difficult
❌ Complex in large systems

---

# 2. Orchestration Saga

In Orchestration:

✅ One central controller called Orchestrator manages everything.

It tells each service:

* What to do
* When to do
* What to rollback

---

# Flow Example

```text id="8d6o4x"
Orchestrator
    ↓
Call Order Service
    ↓
Call Payment Service
    ↓
Call Inventory Service
```

If failure happens:

```text id="4v5qvn"
Orchestrator
    ↓
Refund Payment
    ↓
Cancel Order
```

---

# Advantages

✅ Easy to manage
✅ Easy debugging
✅ Better for complex systems

---

# Disadvantages

❌ Central controller dependency
❌ Slightly tighter coupling

---

# Simple Difference

| Choreography              | Orchestration              |
| ------------------------- | -------------------------- |
| Event-based               | Central Controller-based   |
| No master service         | One Orchestrator service   |
| Services react themselves | Orchestrator controls flow |
| Hard debugging            | Easy debugging             |
| Best for small systems    | Best for complex systems   |

---

# Real-Time Analogy

## Choreography

Like dance group:

Everyone knows their next step automatically.

---

## Orchestration

Like orchestra:

One conductor controls everyone.

---

# Interview One-Line Answer

> In Choreography Saga, services communicate through events without a central controller, 
  whereas in Orchestration Saga, a central orchestrator controls the complete transaction flow.
