# ❓ What is Single Responsibility Principle (SRP)?

## ✅ Interview Ready Answer

> Single Responsibility Principle (SRP) states that a class should have only one responsibility or one reason to change. This helps keep the code clean, maintainable, and easier to modify or test.

---

# 🔥 One-Line Answer (Most Important)

> SRP states that a class should have only one responsibility and one reason to change.

---

# ✅ Simple Real-Time Understanding

If one class handles:

* database logic
* email sending
* report generation

❌ then SRP is violated.

Instead:

* separate classes should handle separate responsibilities.

---

# ✅ Spring Boot Example

```text id="1yv1f1"
Controller → Handles request
Service → Business logic
Repository → Database operations
```

Each layer has:

```text id="nv4xv4"
single responsibility
```

This is SRP in real projects.

---

# ✅ Why SRP Is Important

Benefits:

* easy maintenance
* better readability
* easier testing
* fewer side effects
* better scalability

---

# ❌ Problem If SRP Is Not Followed

If one class handles too many things:

* code becomes tightly coupled
* changes affect multiple functionalities
* debugging becomes difficult
* testing becomes hard

---

# 🔥 Simple Interview-Friendly Explanation

You can also say:

> SRP means one class should focus on one job only, so changes in one functionality do not affect unrelated functionalities.

---

# 🔥 Follow-Up Questions They Ask

Usually interviewer next asks:

```text id="wz7znq"
1. Give real-time example of SRP
2. How SRP is used in Spring Boot
3. How to identify SRP violation
```
