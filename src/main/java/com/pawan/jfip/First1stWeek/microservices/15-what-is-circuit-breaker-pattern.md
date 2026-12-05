# ❓ What is Circuit Breaker Pattern?

## ✅ Interview Ready Answer

> Circuit Breaker is a design pattern used in microservices to prevent repeated calls to a failing service. When a service experiences continuous failures, the circuit breaker temporarily stops requests to that service and returns a fallback response, preventing cascading failures and improving system resilience.

---

# 🔥 One-Line Answer (Most Important)

> Circuit Breaker prevents repeated calls to a failing service and provides a fallback response to avoid system-wide failures.

---

# ✅ Why Do We Need Circuit Breaker?

Suppose:

```text
Order Service
      ↓
Payment Service
```

Normally:

```text
Order Service
      ↓
Payment Service
      ↓
Success
```

---

### Problem Scenario

Payment Service goes down:

```text
Order Service
      ↓
Payment Service ❌
```

Without Circuit Breaker:

```text
Request 1 → Fail
Request 2 → Fail
Request 3 → Fail
Request 100 → Fail
```

Order Service keeps trying.

This can:

* waste resources
* increase response time
* cause cascading failures

---

# ✅ Solution: Circuit Breaker

After detecting multiple failures:

```text
Order Service
      ↓
Circuit Breaker OPEN
      ↓
Stop Calling Payment Service
```

Instead:

```text
Fallback Response
```

is returned.

---

# ✅ Three States of Circuit Breaker

### 1️⃣ Closed State (Normal)

```text
Request
   ↓
Service
```

Everything is working.

---

### 2️⃣ Open State (Failure)

Too many failures detected.

```text
Request
   ↓
Circuit Open
   ↓
Fallback
```

No call goes to the failing service.

---

### 3️⃣ Half-Open State (Testing)

After some time:

```text
Send Few Requests
```

If successful:

```text
Circuit Closed
```

If failed:

```text
Circuit Open Again
```

---

# ✅ Real-Life Example

Think of an electrical circuit breaker.

When there is an overload:

```text
Electricity Cut Off
```

to protect appliances.

Similarly:

```text
Failing Service
       ↓
Circuit Breaker Stops Calls
```

to protect the application.

---

# ✅ Spring Boot Example

Most commonly used library:

Resilience4j

```java
@CircuitBreaker(
    name = "paymentService",
    fallbackMethod = "fallbackResponse"
)
public String processPayment() {
    ...
}
```

Fallback:

```java
public String fallbackResponse(Exception ex) {
    return "Payment Service Temporarily Unavailable";
}
```

---

# ✅ Benefits

* Prevents cascading failures
* Improves system stability
* Faster failure handling
* Better user experience
* Protects dependent services

---

# 🎯 Best Interview Answer (30 Seconds)

> Circuit Breaker is a fault-tolerance pattern used in microservices. When a service continuously fails, the circuit breaker stops sending requests to that service and returns a fallback response. This prevents cascading failures and improves system resilience. In Spring Boot, Resilience4j is commonly used to implement this pattern.

---

# 🔥 Practical Interview Question

### ❓ What happens if Payment Service is down?

Answer:

> Without a circuit breaker, Order Service continues calling Payment Service and may become slow or fail. With a circuit breaker, requests are blocked temporarily and a fallback response is returned until the service recovers.

---

# 🔥 Easy Shortcut

Remember:

```text
Service Failing
      ↓
Stop Calling It
      ↓
Return Fallback
      ↓
Retry Later
```

That's the entire Circuit Breaker pattern in one flow.
