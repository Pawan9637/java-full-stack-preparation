# 03) Heap Vs Stack Memory

## Heap Memory

-> Used to store Objects (and instance variables of objects)
-> Shared across ALL threads of the application (single Heap per JVM)
-> Objects in Heap are managed/cleaned by Garbage Collector
-> Heap memory size is larger compared to Stack
-> Access is relatively slower than Stack
-> If Heap memory is full -> "OutOfMemoryError: Java Heap Space"

## Stack Memory

-> Used to store Method call frames, Local variables, Reference variables (pointing to heap objects)
-> Each Thread has its OWN separate Stack (not shared)
-> Memory is automatically allocated and deallocated as methods are called and returned (LIFO - Last In First Out order)
-> Stack memory size is smaller compared to Heap
-> Access is faster than Heap
-> If Stack memory is full (Ex: deep/infinite recursion) -> "StackOverflowError"

## Example

```java
public class Test {
    public static void main(String[] args) {       // main() frame pushed to Stack
        int x = 10;                                  // x stored in Stack (primitive, local variable)
        Student s = new Student();                   // 's' reference stored in Stack, actual Student object stored in Heap
        calculate(x);                                 // calculate() frame pushed to Stack
    }

    static void calculate(int num) {
        int result = num * 2;                         // result, num stored in Stack
    }                                                  // calculate() frame popped from Stack after method ends
}
```

### Note: Primitive local variables and Object references are stored in Stack. The actual Object data is always stored in Heap

## Interview Answer (Short):

"Heap memory stores actual objects and is shared across all threads, managed by the Garbage Collector, and throws OutOfMemoryError when full. Stack memory stores method call frames and local variables/references, is separate per thread, follows LIFO order, is faster than Heap, and throws StackOverflowError when full (typically due to deep or infinite recursion)."
