# ❓ How to Identify SRP Violation in Code?

## ✅ Interview Ready Answer

> SRP violation occurs when a class has multiple responsibilities or multiple reasons to change. If a single class handles unrelated tasks such as business logic, database operations, email notifications, and report generation, it is violating the Single Responsibility Principle.

---

# 🔥 One-Line Answer (Most Important)

> A class violates SRP when it performs multiple unrelated responsibilities and has more than one reason to change.

---

# ✅ Easy Way to Identify SRP Violation

Ask yourself:

```text id="8h8e7w"
Does this class have more than one job?
```

If:

```text id="2uvb4w"
YES
```

then SRP is probably violated.

---

# ❌ Example of SRP Violation

```java id="ch3sd4"
class EmployeeService {

    void saveEmployee() {
        // database logic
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

```text id="h29xow"
Database Responsibility
Email Responsibility
Report Responsibility
```

Three different responsibilities.

❌ SRP Violation

---

# ✅ Correct Design

Split responsibilities:

```text id="nfdjlwm"
EmployeeService → Business Logic
EmailService → Email Handling
ReportService → Report Generation
```

Now each class has:

```text id="szvtx6"
one responsibility
```

✅ SRP followed

---

# ✅ Real Project Example

Suppose in your Spring Boot project:

```java id="q8nzm4"
DashboardService
```

contains:

```text id="tr3clw"
Business Logic
Database Queries
Email Notifications
Kafka Publishing
```

inside one class.

This is a warning sign.

Better approach:

```text id="jlwmec"
DashboardService
NotificationService
KafkaProducerService
Repository
```

Separate concerns.

---

# ✅ Common Signs of SRP Violation

### 1. Very Large Class

```text id="6s0zrr"
1000+ lines
```

### 2. Too Many Methods

```text id="xhn7xj"
save()
sendEmail()
generatePdf()
publishKafka()
```

### 3. Multiple Teams Modify Same Class

Different changes affecting same file.

### 4. Class Name Doesn't Match Responsibility

Example:

```text id="00dvr4"
UserManager
```

doing:

* user management
* payments
* reporting
* notifications

---

# 🎯 Interview Shortcut

If interviewer asks:

> How do you identify SRP violation?

Answer:

> If a class has multiple responsibilities or multiple reasons to change, it is likely violating SRP and should be split into smaller focused classes.

This is usually the answer interviewers expect.
