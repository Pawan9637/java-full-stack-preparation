# ❓ What is API Gateway?

## ✅ Interview Ready Answer

> API Gateway is a single entry point for all client requests in a microservices architecture. It receives requests from clients, routes them to the appropriate microservice, and can also handle cross-cutting concerns such as authentication, authorization, logging, rate limiting, and load balancing.

---

# 🔥 One-Line Answer (Most Important)

> API Gateway acts as a single entry point that routes client requests to the appropriate microservices.

---

# ✅ Why Do We Need API Gateway?

Without API Gateway:

```text
Frontend
   ↓
User Service
Order Service
Payment Service
Inventory Service
Notification Service
```

Frontend must know:

* all service URLs
* all endpoints
* service locations

This becomes difficult to manage.

---

# ✅ With API Gateway

```text
Frontend
    ↓
API Gateway
    ↓
------------------
User Service
Order Service
Payment Service
Inventory Service
------------------
```

Frontend talks only to:

```text
API Gateway
```

Gateway handles routing.

---

# ✅ Real-Time Example

Suppose user opens:

```text
Order Dashboard
```

Frontend calls:

```text
/api/orders
```

API Gateway receives request and forwards it to:

```text
Order Service
```

Client doesn't know where the service is running.

---

# ✅ Responsibilities of API Gateway

### 1️⃣ Request Routing

```text
/api/users
       ↓
User Service
```

```text
/api/orders
       ↓
Order Service
```

---

### 2️⃣ Authentication & Authorization

Validate:

```text
JWT Token
OAuth Token
```

before forwarding requests.

---

### 3️⃣ Load Balancing

Distribute traffic among multiple service instances.

---

### 4️⃣ Logging & Monitoring

Centralized request tracking.

---

### 5️⃣ Rate Limiting

Prevent excessive requests.

---

# ✅ Popular API Gateway Technologies

For Spring Boot interviews:

* Spring Cloud Gateway
* Netflix Zuul (older projects)
* Kong
* NGINX API Gateway

Most modern Spring Boot projects use:

```text
Spring Cloud Gateway
```

---

# ✅ Real Project Understanding

In a microservices environment:

```text
Angular UI
      ↓
API Gateway
      ↓
Dashboard Service
Validation Service
Notification Service
```

The frontend never directly calls individual services.

---

# ❌ Without API Gateway

Problems:

* frontend manages multiple URLs
* duplicated security logic
* difficult monitoring
* difficult routing management

---

# 🎯 Best Interview Answer (30 Seconds)

> API Gateway is a single entry point for client requests in a microservices architecture. It routes requests to the appropriate microservices and handles common concerns such as authentication, logging, rate limiting, and load balancing, simplifying communication between clients and services.

---

# 🔥 Very Common Follow-Up

Interviewers often ask:

### ❓ What is Service Discovery and how does API Gateway find services?

Expected answer:

> Service Discovery maintains the list of available microservice instances. API Gateway uses it to dynamically locate and route requests to the correct service without hardcoding URLs.

This naturally leads to the next question:

```text
09-what-is-service-discovery.md
```
