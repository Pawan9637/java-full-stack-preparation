# 19) What is Fail-Fast Vs Fail-Safe ?

## Fail-Fast Iterator

	-> IMMEDIATELY throws ConcurrentModificationException if the collection is structurally modified during iteration
	-> Structural modification means: adding/removing elements (NOT just updating existing elements)
	-> Works on the ACTUAL collection (creates a snapshot of expected modifications count)
	-> Most standard collection iterators are fail-fast (ArrayList, HashMap, HashSet, etc.)

## How Fail-Fast works:

		-> Iterator maintains a "expectedModCount" (expected modification count)
		-> When collection is modified, its "modCount" increases
		-> Iterator checks if expectedModCount == modCount before each operation
		-> If they don't match -> throws ConcurrentModificationException

## Example of Fail-Fast:

```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
Iterator<String> iterator = list.iterator();

while (iterator.hasNext()) {
    String item = iterator.next();
    if (item.equals("B")) {
        list.remove(item); //ConcurrentModificationException thrown
    }
}
```

## Fail-Safe Iterator

	-> Does NOT throw ConcurrentModificationException if collection is modified during iteration
	-> Works on a CLONE/SNAPSHOT of the collection (or operates differently to avoid conflicts)
	-> Modifications to original collection are NOT reflected in the iterator
	-> Concurrent collection iterators are typically fail-safe (ConcurrentHashMap, CopyOnWriteArrayList)

## Example of Fail-Safe:

```java
List<String> list = new CopyOnWriteArrayList<>(Arrays.asList("A", "B", "C"));
Iterator<String> iterator = list.iterator();

while (iterator.hasNext()) {
    String item = iterator.next();
    if (item.equals("B")) {
        list.remove(item); //No exception thrown
    }
}
//Iterator still sees "B" because it works on a snapshot
```

## Key Differences:

		1) Exception behavior: Fail-fast (throws exception) vs Fail-safe (no exception)
		2) Data source: Fail-fast (actual collection) vs Fail-safe (snapshot/clone)
		3) Memory overhead: Fail-fast (less) vs Fail-safe (more due to cloning)
		4) Performance: Fail-fast (faster) vs Fail-safe (slower due to cloning)

## When to use which:

		-> Fail-fast: When you want to detect concurrent modifications early (most common use cases)
		-> Fail-safe: When you need to iterate while other threads might modify the collection

## Interview Answer (Short):

"Fail-fast iterators immediately throw ConcurrentModificationException if the collection is modified during iteration, while fail-safe iterators don't throw exceptions and work on a snapshot of the collection. Fail-fast iterators work on the actual collection and are faster but less memory efficient, while fail-safe iterators work on cloned data and are slower but safer for concurrent modifications. Most standard collections like ArrayList and HashMap have fail-fast iterators, while concurrent collections like ConcurrentHashMap have fail-safe iterators."
