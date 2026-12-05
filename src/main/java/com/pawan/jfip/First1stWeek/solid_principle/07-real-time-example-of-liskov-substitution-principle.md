# ❓ Real-Time Example of Liskov Substitution Principle (LSP)

## ✅ Interview Ready Answer

> A real-time example of LSP is a payment system where different payment implementations like CreditCardPayment and UpiPayment can replace the parent PaymentService interface without breaking application behavior. All child classes should follow the same expected contract and behavior.

---

# 🔥 One-Line Answer (Most Important)

> LSP is followed when child classes can replace parent classes without changing application behavior.

---

# ✅ Simple Real-Time Example

## ✅ Good Design (Following LSP)

```java id="yx9htx"
interface PaymentService {
    void pay();
}
```

Implementations:

```java id="l6yc4z"
class CreditCardPayment implements PaymentService {
    public void pay() {
        System.out.println("Card Payment");
    }
}
```

```java id="hz1ovf"
class UpiPayment implements PaymentService {
    public void pay() {
        System.out.println("UPI Payment");
    }
}
```

Now anywhere:

```java id="jlwmdo"
PaymentService payment = new UpiPayment();
payment.pay();
```

or

```java id="g8ld0m"
PaymentService payment = new CreditCardPayment();
payment.pay();
```

works correctly.

✅ child classes properly replace parent type.

---

# ❌ Bad Real-Time Example (LSP Violation)

Suppose:

```java id="h4wte9"
class Vehicle {
    void startEngine() {
        System.out.println("Engine Started");
    }
}
```

Now:

```java id="m8gxiw"
class Bicycle extends Vehicle {
}
```

Problem:

```text id="07h9jy"
Bicycle has no engine
```

But code assumes:

```java id="yj8mvo"
Vehicle v = new Bicycle();
v.startEngine();
```

Behavior becomes incorrect.

❌ LSP violation.

---

# ✅ Spring Boot Practical Understanding

In Spring Boot:

* service implementations
* strategy pattern
* repository implementations

should all behave correctly according to interface contract.

Example:

```text id="20xg0q"
NotificationService
   ↓
EmailNotificationService
SmsNotificationService
```

All implementations should work properly wherever NotificationService is used.

---

# 🔥 Easy Shortcut to Remember

LSP means:

```text id="6sq3zq"
Child class should not surprise or break parent class behavior.
```

This is the easiest interview understanding.