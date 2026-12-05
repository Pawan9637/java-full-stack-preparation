# ❓ How does Strategy Pattern support Open Closed Principle (OCP)?

## ✅ Interview Ready Answer

> Strategy Pattern supports the Open Closed Principle by allowing new behaviors or algorithms to be added through new strategy implementations without modifying existing code. Existing classes remain unchanged, while new functionality is introduced by creating new strategy classes.

---

# 🔥 One-Line Answer (Most Important)

> Strategy Pattern supports OCP by enabling new functionality through new implementations without modifying existing code.

---

# ✅ Why Strategy Pattern and OCP Are Related

Remember OCP:

```text id="e0spqn"
Open for Extension
Closed for Modification
```

Strategy Pattern achieves exactly this.

---

# ❌ Without Strategy Pattern

Suppose a payment system:

```java id="gwzgti"
if(type.equals("CARD")) {
   // Card Payment
}
else if(type.equals("UPI")) {
   // UPI Payment
}
else if(type.equals("PAYPAL")) {
   // PayPal Payment
}
```

Problem:

* every new payment type requires code modification
* risk of bugs
* OCP violated

---

# ✅ With Strategy Pattern

### Interface

```java id="64um3p"
public interface PaymentStrategy {
    void pay();
}
```

### Implementations

```java id="dnfztz"
CardPaymentStrategy
UpiPaymentStrategy
PaypalPaymentStrategy
```

Now if business wants:

```text id="hnukxk"
Net Banking
```

Simply create:

```java id="tud1v3"
class NetBankingStrategy
        implements PaymentStrategy
```

No changes to existing code.

✅ OCP followed

---

# ✅ Real-Time Example

### Notification System

```text id="j6mxxl"
EmailNotification
SmsNotification
PushNotification
```

All implement:

```java id="fhgzws"
NotificationStrategy
```

Tomorrow:

```text id="v2f0ot"
WhatsApp Notification
```

Add new implementation only.

No modification of old code.

---

# ✅ Spring Boot Practical Example

In Spring Boot:

```text id="ln4xrm"
PaymentService Interface
        ↓
CardPaymentService
UpiPaymentService
PaypalPaymentService
```

New payment methods can be added by creating new implementations.

Existing code remains untouched.

---

# 🎯 Interview Shortcut

If interviewer asks:

> How does Strategy Pattern support OCP?

Answer:

> Strategy Pattern supports OCP by allowing new strategies to be added through new implementations instead of modifying existing code, making the system extensible and maintainable.

---

# 🔥 Reality Check

For a 5-year Spring Boot interview, they usually don't expect a deep design pattern discussion.

They mainly want to hear:

```text id="4h8h6x"
New implementation added
        ↓
Existing code unchanged
        ↓
OCP achieved
```

That's the key connection between Strategy Pattern and OCP.
