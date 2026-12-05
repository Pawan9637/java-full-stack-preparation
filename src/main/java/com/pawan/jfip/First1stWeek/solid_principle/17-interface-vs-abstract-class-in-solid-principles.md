# ❓ Interface vs Abstract Class (In SOLID Principles)

## ✅ Interview Ready Answer

> An interface defines a contract that classes must follow, while an abstract class provides both abstraction and common implementation. In SOLID-based design, interfaces are generally preferred because they promote loose coupling and support Dependency Inversion Principle (DIP).

---

# 🔥 One-Line Answer (Most Important)

> Interface defines "what to do", whereas an abstract class can define both "what to do" and "how to do it".

---

# ✅ Comparison Table

| Interface                             | Abstract Class                             |
| ------------------------------------- | ------------------------------------------ |
| Defines contract                      | Defines contract + common implementation   |
| Supports multiple inheritance         | Supports single inheritance                |
| Promotes loose coupling               | Shares common code                         |
| Used heavily in DIP                   | Used when common behavior is needed        |
| All variables are public static final | Can have instance, static, final variables |
| No constructors                       | Can have constructors                      |

---

# ✅ Real-Time Example

### Interface

```java id="l08ob8"
public interface PaymentService {
    void pay();
}
```

Implementations:

```java id="2cuv1o"
class UpiPaymentService
class CardPaymentService
```

Controller depends on:

```java id="ml7nwy"
PaymentService
```

not implementation.

✅ DIP followed

---

### Abstract Class Example

```java id="93spg0"
abstract class Payment {

    public void validate() {
        System.out.println("Validation");
    }

    abstract void pay();
}
```

All child classes get:

```text id="wmds3e"
common validation logic
```

---

# ✅ Why Interface Is Preferred in Spring Boot

Spring Boot commonly uses:

```java id="rsvvrq"
UserService
```

```java id="2i3d11"
UserServiceImpl
```

and injects:

```java id="vfw97v"
@Autowired
private UserService userService;
```

This provides:

* loose coupling
* easy testing
* easy implementation replacement

which supports SOLID principles.

---

# ✅ When to Use Interface?

Use interface when:

* multiple implementations are possible
* loose coupling is required
* following DIP
* designing contracts

Example:

```text id="07ijpc"
PaymentService
NotificationService
UserService
```

---

# ✅ When to Use Abstract Class?

Use abstract class when:

* common code is shared
* common state/fields exist
* partial implementation is needed

Example:

```text id="d7pr7h"
Animal
Vehicle
Employee
```

---

# 🎯 Interviewer's Expected Answer

For Spring Boot interviews, a very strong answer is:

> We generally prefer interfaces because they support loose coupling and Dependency Injection. Abstract classes are used when multiple classes need to share common implementation.

This is usually enough for a 5-year Java Spring Boot interview.
