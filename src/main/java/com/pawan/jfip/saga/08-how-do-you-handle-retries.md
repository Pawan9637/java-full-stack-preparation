# 08 - How Do You Handle Retries in Microservices?

# Why Retries Are Needed?

In Microservices, failures can happen temporarily because of:

* Network issue
* Service down
* Timeout
* High traffic

Sometimes service may work if we try again after few seconds.

So we use:

✅ Retry Mechanism

---

# Example

Order Service calls Payment Service.

First call fails ❌

Instead of failing immediately:

Application retries again.

```text id="wx70nd"
Try 1 ❌
Try 2 ❌
Try 3 ✅
```

Now request succeeds.

---

# Common Retry Techniques

## 1. Fixed Retry

Retry after fixed time.

Example:

```text id="zncj1m"
Retry every 5 seconds
```

---

## 2. Exponential Backoff

Retry delay increases gradually.

Example:

```text id="e1k6rr"
1 sec → 2 sec → 4 sec → 8 sec
```

This avoids overloading system.

---

# Important Point

Retries should NOT happen infinitely.

We set:

✅ Max Retry Count

Example:

```text id="89o0kf"
Maximum 3 retries
```

After limit exceeded:

❌ Mark request failed
✅ Trigger fallback or compensation

---

# Retry + Saga Example

## Step 1

Payment Service temporarily down ❌

---

## Step 2

Retry happens automatically.

---

## Step 3

If still fails after retries:

Saga starts compensation transaction.

Example:

```text id="j3vq4p"
Cancel Order
```

---

# Tools Commonly Used

* Spring Retry
* Resilience4j
* Kafka Retry Topics

---

# Important Interview Point

Retries are mainly used for:

✅ Temporary failures

NOT for:

❌ Permanent business failures

Example:

* Network timeout → Retry ✅
* Invalid card details → No Retry ❌

---

# Interview One-Line Answer

> Retries are used in microservices to handle temporary failures by automatically reattempting failed requests using techniques like fixed retry or exponential backoff, usually with a maximum retry limit.
