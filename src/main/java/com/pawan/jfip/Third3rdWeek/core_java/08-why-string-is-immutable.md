# 08) Why String is Immutable ?

-> Immutable means once a String object is created, its value CANNOT be changed

## Example

```java
String s = "Hello";
s.concat(" World"); //this does NOT modify original "Hello", it creates a NEW String object
System.out.println(s); //still prints "Hello"

s = s.concat(" World"); //now s points to the NEW object "Hello World"
```

-> Internally, String class stores its character data in a final array, and doesn't provide any method to change that array's content directly. Any operation that "looks like modification" (concat, replace, substring etc) actually returns a NEW String object

## Why did Java designers make String Immutable ? (Reasons)

### 1) String Pool Optimization

		-> Since multiple references can point to the SAME String object in the pool, if String was mutable, changing the value through ONE reference would unexpectedly affect ALL other references pointing to the same pooled object - causing major bugs

### 2) Security

		-> Strings are widely used for sensitive data (Ex: database URLs, usernames, file paths, network connections)
		-> If String was mutable, a malicious code could change the value after validation but before usage (Ex: security checks could be bypassed)

### 3) Thread Safety

		-> Since immutable objects cannot be changed, they are automatically Thread-Safe (no synchronization needed when sharing String objects across multiple threads)

### 4) HashCode Caching

		-> Since String value never changes, its hashCode can be calculated ONCE and cached/reused
		-> This makes Strings very efficient to use as HashMap keys (no need to recalculate hashCode every time)

### 5) Class Loading Mechanism

		-> Java uses Strings to identify class names while loading classes (Class.forName("..."))
		-> If String was mutable, someone could change the class name after validation, leading to loading of wrong/malicious classes

## Interview Answer (Short):

"String is made immutable in Java mainly because of String Pool optimization (so changing value through one reference doesn't affect other references pointing to the same pooled object), Security (preventing tampering of sensitive String values like usernames/URLs after validation), Thread Safety (immutable objects are inherently thread-safe), and Performance (hashCode can be cached once since the value never changes, making Strings efficient as HashMap keys)."
