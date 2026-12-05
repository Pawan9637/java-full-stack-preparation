# 18) TreeMap Vs HashMap

## HashMap

	-> Internally uses HASH TABLE (array of buckets with linked lists/trees)
	-> Does NOT maintain any order (keys are stored based on hash codes)
	-> Faster performance: O(1) average time for get/put/remove operations
	-> Allows ONE null key and MULTIPLE null values
	-> Use when: Order doesn't matter, performance is priority

## TreeMap

	-> Internally uses RED-BLACK TREE (self-balancing binary search tree)
	-> Maintains keys in SORTED order (natural ordering or custom Comparator)
	-> Slower performance: O(log n) time for get/put/remove operations
	-> Does NOT allow null keys (throws NullPointerException)
	-> Use when: Sorted order of keys is required

## Key Differences:

		1) Ordering: HashMap (no order) vs TreeMap (sorted order)
		2) Performance: HashMap (O(1)) vs TreeMap (O(log n))
		3) Null keys: HashMap (allows one) vs TreeMap (doesn't allow)
		4) Internal structure: HashMap (hash table) vs TreeMap (red-black tree)

## Example: HashMap (no order)

```java
Map<Integer, String> hashMap = new HashMap<>();
hashMap.put(3, "Three");
hashMap.put(1, "One");
hashMap.put(2, "Two");
System.out.println(hashMap); //Order not guaranteed, Ex: {1=One, 2=Two, 3=Three} or any order
```

## Example: TreeMap (sorted order)

```java
Map<Integer, String> treeMap = new TreeMap<>();
treeMap.put(3, "Three");
treeMap.put(1, "One");
treeMap.put(2, "Two");
System.out.println(treeMap); //Always sorted: {1=One, 2=Two, 3=Three}
```

## TreeMap with custom ordering:

```java
//Reverse order
Map<Integer, String> reverseTreeMap = new TreeMap<>(Collections.reverseOrder());
reverseTreeMap.put(1, "One");
reverseTreeMap.put(3, "Three");
reverseTreeMap.put(2, "Two");
System.out.println(reverseTreeMap); //{3=Three, 2=Two, 1=One}
```

## When to use which:

		-> Use HashMap when:
				* Order doesn't matter
				* Need fastest possible performance
				* Need to store null keys

		-> Use TreeMap when:
				* Need keys in sorted order
				* Need range operations (like finding keys between certain values)
				* Need to find first/last key

## Real-time use cases:

		-> HashMap: Caching, counting occurrences, general key-value storage
		-> TreeMap: Implementing phone directory (sorted by name), maintaining leaderboard scores, range queries

## Interview Answer (Short):

"HashMap provides O(1) average performance but doesn't maintain any order of keys, while TreeMap provides O(log n) performance and maintains keys in sorted order using a Red-Black tree. HashMap allows one null key and is faster for general key-value operations, whereas TreeMap doesn't allow null keys but is ideal when you need sorted keys or range operations. Use HashMap for performance-critical applications where order doesn't matter, and TreeMap when you need keys maintained in sorted order."
