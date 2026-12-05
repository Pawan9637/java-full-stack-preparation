# ❓ Real-Time Example of Single Responsibility Principle (SRP)

## ✅ Interview Ready Answer

> A real-time example of SRP in Spring Boot is separating Controller, Service, and Repository layers.
>
> The Controller handles HTTP requests, the Service contains business logic, and the Repository handles database operations. Each class has only one responsibility, making the application easier to maintain and extend.

---

# 🔥 One-Line Answer (Most Important)

> In Spring Boot, SRP is followed by separating Controller, Service, and Repository layers, where each layer handles only one responsibility.

---

# ✅ Simple Real-Time Example

## ❌ Bad Design (SRP Violation)

```java id="79zdqc"
class EmployeeService {
    
    void saveEmployee() {
        // business logic
    }

    void sendEmail() {
        // email logic
    }

    void generateReport() {
        // report logic
    }
}
```

Problem:

* one class doing multiple jobs
* hard to maintain
* hard to test

---

# ✅ Good Design (Following SRP)

```text id="1hfq2h"
EmployeeService     → Business Logic
EmailService        → Email Handling
ReportService       → Report Generation
```

Each class has:

```text id="zdb8mz"
single responsibility
```

---

# ✅ Real Project Example (Very Good for You)

In your Spring Boot project:

```text id="d8mjlwm"
Controller → Receives API request
Service → Processes dashboard/business logic
Repository → Executes Oracle DB queries
```

This is a practical implementation of SRP.

---

# ✅ Why This Is Better

Benefits:

* easier debugging
* easier testing
* reusable code
* easier maintenance
* fewer side effects during changes

---

# 🔥 Mature Interview Statement

You can also say:

> SRP helps avoid “God classes” where one class becomes responsible for too many functionalities.
