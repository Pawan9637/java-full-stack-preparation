# 09) Difference between String, StringBuilder and StringBuffer

## String

-> Immutable (value cannot be changed once created)
-> Every modification creates a NEW object
-> Stored in String Pool (if created using literal)
-> Not efficient for frequent String modifications (creates many objects, more memory & GC overhead)
-> Thread-safe (because immutable)
-> Use when: value doesn't change often (Ex: constants, fixed text)

## StringBuilder

-> Mutable (value CAN be changed without creating new object)
-> NOT Thread-safe (no synchronization on methods)
-> Faster performance (since no synchronization overhead)
-> Introduced in Java 5
-> Use when: String manipulation needed in SINGLE-threaded environment

## Example

```java
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World"); //modifies same object, no new object created
System.out.println(sb); //Hello World
```

## StringBuffer

-> Mutable (same as StringBuilder)
-> Thread-safe (methods are synchronized)
-> Slower performance compared to StringBuilder (due to synchronization overhead)
-> Available since Java 1.0 (older than StringBuilder)
-> Use when: String manipulation needed in MULTI-threaded environment (shared across threads)

## Example

```java
StringBuffer sbf = new StringBuffer("Hello");
sbf.append(" World");
```

### Note: Both StringBuilder and StringBuffer have the SAME methods (append, insert, delete, reverse etc), the only difference is Thread-Safety and Performance

## Quick Comparison Table (in prose form):

		-> If immutability is needed -> use String
		-> If mutability needed + single-threaded -> use StringBuilder (faster)
		-> If mutability needed + multi-threaded -> use StringBuffer (thread-safe but slower)

## Interview Answer (Short):

"String is immutable, so every modification creates a new object, making it inefficient for frequent changes but inherently thread-safe. StringBuilder is mutable and faster because it's not synchronized, suitable for single-threaded string manipulation. StringBuffer is also mutable but thread-safe due to synchronized methods, making it slower than StringBuilder but suitable for multi-threaded environments."
