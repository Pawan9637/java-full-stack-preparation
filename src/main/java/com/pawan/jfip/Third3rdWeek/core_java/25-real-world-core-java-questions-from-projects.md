# 25) Real-World Core Java Questions from Projects

## Scenario 1: "How do you handle NullPointerException in your project ?"

-> Use proper null checks before accessing object methods/fields
-> Use Optional<T> (introduced in Java 8) to represent values that may or may not be present, avoiding explicit null checks
-> Use Objects.requireNonNull() to fail fast with clear error message
-> Initialize collections/objects properly instead of leaving them null (Ex: empty ArrayList instead of null)

## Example

```java
Optional<User> userOpt = userRepository.findById(id);
User user = userOpt.orElseThrow(() -> new UserNotFoundException("User not found"));
```

## Scenario 2: "Why did you use ConcurrentHashMap instead of HashMap in your project ?"

-> HashMap is NOT thread-safe -> if multiple threads modify it concurrently, it can lead to data corruption/inconsistent state (or even infinite loop in older Java versions during resizing)
-> ConcurrentHashMap is thread-safe -> allows concurrent read/write operations using internal segment-based locking (much better performance than fully synchronizing a HashMap or using Hashtable)
-> Used ConcurrentHashMap in caching layer where multiple threads were reading/updating cache simultaneously

## Scenario 3: "How do you avoid Memory Leaks in a long-running application ?"

-> Always close resources (DB connections, file streams) using try-with-resources
-> Avoid unnecessary static collections holding object references
-> Properly remove event listeners/callbacks when no longer needed
-> Use Profiling tools (VisualVM, JProfiler) periodically to detect leaks before they become production issues

## Scenario 4: "How do you ensure Thread Safety in a multi-threaded module of your project ?"

-> Used synchronized keyword on critical sections (methods/blocks) where shared mutable state was being modified
-> Used java.util.concurrent classes (ConcurrentHashMap, AtomicInteger, ExecutorService) instead of manually managing threads
-> Preferred Immutable objects wherever possible (immutable objects are automatically thread-safe)
-> Used ThreadLocal where each thread needed its OWN copy of a variable (Ex: storing request-specific data)

## Scenario 5: "How do you handle large file processing without running into Memory issues ?"

-> Avoid loading entire file into memory at once
-> Use Streaming APIs (Ex: BufferedReader, Java 8 Stream with Files.lines()) to process file line-by-line
-> Use Batch Processing -> process data in smaller chunks instead of all at once

## Scenario 6: "How do you compare two objects for sorting (Comparable vs Comparator) ?"

-> Comparable -> implemented INSIDE the class itself, defines the NATURAL/DEFAULT sorting order (compareTo() method), a class can have only ONE natural ordering

## Example

```java
class Student implements Comparable<Student> {
    int marks;

    public int compareTo(Student other) {
        return this.marks - other.marks; //ascending order by marks
    }
}
```

-> Comparator -> implemented as a SEPARATE class (or lambda), used to define MULTIPLE/CUSTOM sorting orders WITHOUT modifying the original class

## Example

```java
Comparator<Student> byNameComparator = (s1, s2) -> s1.name.compareTo(s2.name);

Collections.sort(studentList, byNameComparator);
```

-> Used Comparator in project when we needed to sort the SAME list of objects in MULTIPLE different ways depending on user's request (Ex: sort by name, sort by date, sort by price) - each as a separate Comparator implementation/lambda

## Scenario 7: "How do you handle exceptions properly in a layered architecture (Controller-Service-Repository) ?"

-> Catch SPECIFIC exceptions at the layer where they naturally occur (Ex: SQLException at Repository layer)
-> Convert/wrap low-level exceptions into meaningful CUSTOM business exceptions before propagating up (Ex: wrap SQLException into "DataAccessException" or custom "UserNotFoundException")
-> Avoid catching generic Exception class everywhere (loses specific error context) - catch specific exceptions and let unexpected ones propagate up
-> Handle ALL exceptions centrally at Controller layer using Global Exception Handler (in Spring Boot: @RestControllerAdvice)

## Interview Answer (Short, general framing for this category):

"In real projects, Core Java concepts come up in practical scenarios like avoiding NullPointerException using Optional, choosing ConcurrentHashMap over HashMap for thread-safe caching, preventing memory leaks by properly closing resources, ensuring thread safety using synchronized blocks or java.util.concurrent utilities, processing large files using streaming instead of loading everything into memory, and using Comparator for multiple custom sorting strategies instead of being limited to a single Comparable implementation. The key is connecting these Core Java fundamentals to actual production-grade problem solving, not just definitions."
