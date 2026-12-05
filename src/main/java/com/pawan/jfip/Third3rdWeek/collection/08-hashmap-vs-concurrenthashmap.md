# 08) HashMap Vs ConcurrentHashMap

## HashMap

	-> NOT Thread-Safe
	-> If multiple threads modify a HashMap concurrently (without external synchronization), it can lead to:

			1) Data inconsistency/corruption
			2) ConcurrentModificationException (during iteration)
			3) In older Java versions (before Java 8), could even cause an infinite loop during resizing in multi-threaded scenarios

	-> Suitable for SINGLE-THREADED applications

## ConcurrentHashMap

	-> Thread-Safe, designed specifically for MULTI-THREADED/CONCURRENT environments
	-> Achieves thread-safety WITHOUT locking the ENTIRE map (unlike Hashtable, which locks the whole map for every operation)

	-> Internal Locking Mechanism (How it achieves better performance than Hashtable):

			-> In Java 7 and before: Used "Segment-based locking" -> divided the map into multiple SEGMENTS, and only LOCKED the specific segment being modified (not the entire map), allowing multiple threads to work on DIFFERENT segments simultaneously

			-> In Java 8 and later: Segment-based locking was REMOVED. Instead uses a combination of:

					1) CAS (Compare-And-Swap) operations -> for lock-free updates in most cases
					2) Synchronized blocks only on the SPECIFIC BUCKET/NODE being modified (not the whole map, not even a whole segment)

	-> Allows MULTIPLE threads to READ concurrently without any locking at all
	-> Does NOT allow null key or null values (similar restriction to Hashtable, to avoid ambiguity in concurrent environment about whether a key is "absent" or "mapped to null")
	-> Used heavily in real-time caching layers, shared counters, and any shared state accessed by multiple threads

## Example

```java
Map<String, Integer> map = new ConcurrentHashMap<>();
map.put("count", 1);

//Multiple threads can safely call map.put() / map.get() concurrently without external synchronization
```

## Interview Answer (Short):

"HashMap is not thread-safe and can lead to data corruption or ConcurrentModificationException if accessed by multiple threads concurrently without synchronization. ConcurrentHashMap is thread-safe and designed for concurrent access - in Java 8+, it achieves this using CAS operations and fine-grained synchronized blocks only on the specific bucket being modified (instead of locking the entire map like Hashtable), allowing much better performance in multi-threaded scenarios while also allowing concurrent reads without any locking."
