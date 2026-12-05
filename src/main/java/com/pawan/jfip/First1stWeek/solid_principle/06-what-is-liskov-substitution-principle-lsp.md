# 🔥 Interview Shortcut

If confused in interview, simply remember:

> Child class should not break parent class behavior.

----------------- Understanding Start From here ---------------

# ❓ What is Liskov Substitution Principle (LSP)?

## ✅ Interview Ready Answer

> Liskov Substitution Principle (LSP) states that a child class should be able to replace its parent class without affecting the correctness of the program. In other words, subclasses should behave properly wherever the parent class is used.

---

# 🔥 One-Line Answer (Most Important)

> LSP means a child class should be replaceable for its parent class without breaking application behavior.

---

# ✅ Simple Real-Time Understanding

Suppose:

```text id="yrrrxl"
Bird → Parent Class
```

If:

```text id="e4e0e2"
Penguin extends Bird
```

but Penguin cannot fly while Bird class assumes all birds can fly,
then:
❌ LSP is violated

Because child class is not behaving correctly like parent.

---

# ✅ Simple Example

## ❌ Bad Design (LSP Violation)

```java id="a6yuh9"
class Bird {
    void fly() {
        System.out.println("Flying");
    }
}

class Penguin extends Bird {
    void fly() {
        throw new UnsupportedOperationException();
    }
}
```

Problem:

* Penguin cannot properly replace Bird

---

# ✅ Good Design

Separate behaviors properly:

```text id="qpd25d"
Bird
   ↓
FlyingBird
NonFlyingBird
```

Now subclasses behave correctly.

---

# ✅ Why LSP Is Important

Benefits:

* proper inheritance design
* avoids unexpected behavior
* improves code reliability
* better maintainability

---

# ✅ Spring Boot Practical Understanding

In enterprise applications:

* interface implementations
* strategy patterns
* service implementations

should behave consistently when substituted.

Example:

```text id="iqut0r"
PaymentService
   ↓
CardPaymentService
UpiPaymentService
```

All implementations should behave correctly according to contract.

---

# 🔥 Simple Interview-Friendly Explanation

You can also say:

> LSP ensures that inheritance is used properly so child classes do not break parent class behavior.

---

# 🔥 Important Interview Reality

For 5 years interviews:

* interviewers usually ask simple definition
* maybe one example
* not very deep theoretical discussion

So keep answer:
✅ simple
✅ practical
✅ inheritance-focused




---------------------------------

child class should be able to replace its parent class without affecting the correctness of the program

not able to understand can you exaplin with example

--------------------------
Yes 👍 — this is where most people get confused in LSP.

Let’s understand in the simplest possible way.

---

# 🔥 Main Idea of LSP

Suppose parent class says:

```text id="rjlj8y"
"I can do this work"
```

Then child class should ALSO be able to do that work properly.

If child class cannot do it,
then:
❌ LSP is broken.

---

# ✅ Easy Example

## Parent Class

```java id="iwzlc0"
class Bird {
    void fly() {
        System.out.println("Bird can fly");
    }
}
```

Now programmer assumes:

```text id="9qrv4d"
All birds can fly
```

---

# ❌ Problematic Child Class

```java id="6q0s0d"
class Penguin extends Bird {

    void fly() {
        throw new UnsupportedOperationException();
    }
}
```

Now see the problem.

---

# ❌ What Happens?

Somewhere in code:

```java id="3ehqzs"
Bird b = new Penguin();
b.fly();
```

Expected:

```text id="s87j4u"
Bird should fly
```

Actual:
❌ Exception comes

Program behavior breaks.

---

# 🔥 THIS is LSP Violation

Because:

```text id="qyv2tw"
Penguin cannot properly replace Bird
```

Even though Penguin IS-A Bird in real life,
in programming:
❌ behavior mismatch happened.

---

# ✅ Correct Design

Instead of forcing all birds to fly:

```text id="kw3a0h"
Bird
   ↓
FlyingBird
NonFlyingBird
```

Now:

* Sparrow → FlyingBird
* Penguin → NonFlyingBird

No incorrect behavior.

---

# 🔥 Super Simple Definition

LSP means:

> Child class should behave properly wherever parent class is expected.

---

# ✅ Real-Time Analogy

Suppose:

```text id="wh97p5"
Vehicle → startEngine()
```

Now:

```text id="s8u1qv"
Car extends Vehicle ✅
Bike extends Vehicle ✅
```

Good.

But:

```text id="56m5mn"
Bicycle extends Vehicle ❌
```

because bicycle has:

```text id="z95jsi"
no engine
```

If code expects:

```text id="8dcktx"
vehicle.startEngine()
```

then Bicycle breaks behavior.

Again:
❌ LSP violation.

---

# 🔥 Interview Shortcut

If confused in interview, simply remember:

> Child class should not break parent class behavior.
