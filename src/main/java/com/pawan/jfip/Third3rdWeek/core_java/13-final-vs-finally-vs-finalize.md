# 13) final Vs finally Vs finalize

## final (Keyword)

-> Used to apply restrictions on Class, Method, or Variable

### 1) final class    -> cannot be extended/inherited
### 2) final method   -> cannot be overridden by subclass
### 3) final variable -> value cannot be changed once assigned (becomes constant)

## Example

```java
final int MAX_VALUE = 100; //cannot reassign

final class Vehicle { } //cannot extend this class

class Car {
    final void start() { } //cannot override this method in subclass
}
```

## finally (Block)

-> Used in Exception Handling along with try-catch
-> Code inside finally block ALWAYS executes, whether exception occurs or not (used for cleanup activities like closing connections, streams)

## Example

```java
try {
    //risky code
} catch (Exception e) {
    //handle exception
} finally {
    //this ALWAYS executes (cleanup code)
}
```

### Note: finally block does NOT execute only in extreme cases like System.exit() call or JVM crash

## finalize() (Method)

-> A method defined in Object class
-> Called by Garbage Collector JUST BEFORE an object is destroyed/removed from memory
-> Used (historically) to perform cleanup activities before object is garbage collected

## Example

```java
@Override
protected void finalize() throws Throwable {
    //cleanup code before object destruction
}
```

### Note: finalize() is DEPRECATED since Java 9 (and planned for removal in future versions) because its execution timing is unpredictable (we cannot guarantee WHEN GC will call it, or if it will be called at all). Modern Java recommends using try-with-resources or explicit close() methods (Closeable/AutoCloseable interface) instead of relying on finalize()

## Interview Answer (Short):

"final is a keyword used to restrict modification - applied on classes (cannot be extended), methods (cannot be overridden) or variables (cannot be reassigned). finally is a block used with try-catch that always executes for cleanup purposes regardless of exception occurrence. finalize() is a method called by the Garbage Collector just before object destruction, but it's deprecated in modern Java because its execution is unpredictable - we now use try-with-resources or AutoCloseable instead."
