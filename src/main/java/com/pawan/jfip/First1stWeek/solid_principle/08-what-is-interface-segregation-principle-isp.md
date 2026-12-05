# ❓ What is Interface Segregation Principle (ISP)?

## ✅ Interview Ready Answer

> Interface Segregation Principle (ISP) states that a class should not be
> forced to implement methods it does not use. Instead of one large interface, multiple smaller and specific interfaces should be created.

---

# 🔥 One-Line Answer (Most Important)

> ISP means clients should not be forced to depend on methods they do not need.

---

# ✅ Simple Real-Time Understanding

Suppose we have:

```java id="2h13qf"
interface Worker {
    void work();
    void eat();
}
```

Now:

```text id="zn7lxe"
Robot
```

implements Worker.

Problem:

```text id="fdj9wz"
Robot does not eat
```

But still forced to implement:

```java id="c5tdpb"
eat()
```

❌ ISP violation.

---

# ✅ Correct Design (Following ISP)

Split interfaces:

```java id="n3ry1g"
interface Workable {
    void work();
}
```

```java id="ckv0vf"
interface Eatable {
    void eat();
}
```

Now:

* Human → Workable + Eatable
* Robot → Workable only

✅ no unnecessary methods

---

# ✅ Why ISP Is Important

Benefits:

* cleaner interfaces
* less unnecessary code
* better maintainability
* flexible design
* easier implementation

---

# ✅ Spring Boot Real-Time Understanding

In Spring Boot:
instead of creating:

```text id="bbm2vd"
one huge service interface
```

we create:

```text id="5uvx0p"
small focused interfaces
```

Example:

```text id="nff3du"
EmailNotificationService
SmsNotificationService
PushNotificationService
```

Each service implements only required functionality.

---

# ❌ Problem If ISP Is Not Followed

Without ISP:

* classes implement unused methods
* empty method bodies appear
* tightly coupled design
* harder maintenance

---

# 🔥 Easy Interview Shortcut

Remember:

```text id="xtz3s3"
Do not force classes to implement unnecessary methods.
```

That is ISP.
