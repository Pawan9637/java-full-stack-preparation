# 04) What is Garbage Collection ?

-> In languages like C/C++, programmer is responsible for manually allocating and deallocating memory (using malloc/free, new/delete)

-> If programmer forgets to deallocate memory, it leads to Memory Leaks

-> In Java, JVM automatically manages memory using a process called "Garbage Collection"

=> Garbage Collection is the process of automatically identifying and removing Objects from Heap memory which are no longer referenced/reachable by the application, to free up memory

-> Garbage Collector (GC) is a part of JVM which runs in the background (as a daemon thread) and performs this cleanup automatically

-> Programmer doesn't need to explicitly free memory (unlike C/C++)

## Example

```java
Student s1 = new Student(); //object created in Heap, referenced by s1

s1 = null; //now object has no reference, it becomes eligible for Garbage Collection
```

### Note: We CANNOT force Garbage Collection to run immediately. We can only "request" JVM to run GC using System.gc(), but JVM may or may not honor this request immediately - it's entirely up to JVM's discretion

## Interview Answer (Short):

"Garbage Collection is the automatic process performed by JVM to identify and remove objects from Heap memory that are no longer referenced by the application, freeing up memory without requiring the programmer to manually deallocate it like in C/C++. It runs as a background daemon thread, and while we can request it using System.gc(), JVM decides when to actually run it."
