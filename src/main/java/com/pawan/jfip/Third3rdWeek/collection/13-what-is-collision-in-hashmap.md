# 13) What is Collision in HashMap ?

## Collision

	-> Collision occurs when TWO OR MORE keys produce the SAME bucket index after applying the hash function
	-> In other words, different keys end up in the SAME bucket

## Why collisions happen:

		1) Limited number of buckets (array size) vs potentially unlimited number of keys
		2) Different keys can have the same hashCode() value
		3) Even with different hashCode() values, the hash function (hash & (n-1)) can map them to the same bucket index

## Example of collision:

```java
Map<String, String> map = new HashMap<>();
map.put("Aa", "value1");  //hashCode() = 2112, bucket index = some value
map.put("BB", "value2");  //hashCode() = 2112, bucket index = SAME as "Aa" -> COLLISION
```

## What happens during collision:

		-> HashMap stores multiple entries in the SAME bucket as a LINKED LIST (prior to Java 8)
		-> From Java 8 onwards: if a single bucket has too many collisions (>8 entries by default), it converts that bucket's linked list into a RED-BLACK TREE for better performance

## Impact of collisions:

		1) Performance degradation: O(1) average case becomes O(n) worst case (for linked list buckets) or O(log n) (for tree buckets)
		2) More memory usage: storing linked list nodes or tree nodes
		3) Slower operations: get(), put(), remove() need to traverse the bucket's chain

## How to minimize collisions:

		1) Good hashCode() implementation that distributes keys evenly across buckets
		2) Proper initial capacity to reduce resizing
		3) Appropriate load factor (default 0.75 is usually good)

## Interview Answer (Short):

"Collision in HashMap occurs when two or more different keys produce the same bucket index after applying the hash function, causing them to be stored in the same bucket. This happens because the number of buckets is limited while keys can be unlimited, and different keys can have the same hashCode() value. During collision, HashMap stores the entries as a linked list in that bucket (converted to a Red-Black Tree from Java 8 if there are too many collisions), which can degrade performance from O(1) to O(n) or O(log n) in the worst case."
